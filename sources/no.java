// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class no {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public /* synthetic */ no(TextView textView) {
        this.a = null;
        this.b = null;
        this.c = false;
        this.d = false;
        this.f = textView;
    }

    public final void a() {
        CompoundButton compoundButton = (CompoundButton) this.f;
        Drawable buttonDrawable = compoundButton.getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.c || this.d) {
                Drawable mutate = buttonDrawable.mutate();
                if (this.c) {
                    mutate.setTintList((ColorStateList) this.a);
                }
                if (this.d) {
                    mutate.setTintMode((PorterDuff.Mode) this.b);
                }
                if (mutate.isStateful()) {
                    mutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(mutate);
            }
        }
    }

    public final void b() {
        mo moVar = (mo) this.f;
        Drawable checkMarkDrawable = moVar.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.c || this.d) {
                Drawable mutate = checkMarkDrawable.mutate();
                if (this.c) {
                    mutate.setTintList((ColorStateList) this.a);
                }
                if (this.d) {
                    mutate.setTintMode((PorterDuff.Mode) this.b);
                }
                if (mutate.isStateful()) {
                    mutate.setState(moVar.getDrawableState());
                }
                moVar.setCheckMarkDrawable(mutate);
            }
        }
    }

    public final Bundle c(String str) {
        if (!this.d) {
            qmb.g("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
            return null;
        }
        Bundle bundle = (Bundle) this.a;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = (Bundle) this.a;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = (Bundle) this.a;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.a = null;
        return bundle2;
    }

    public final ny9 d() {
        String str;
        ny9 ny9Var;
        Iterator it = ((hx9) this.f).iterator();
        do {
            dx9 dx9Var = (dx9) it;
            if (!dx9Var.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) dx9Var.next();
            entry.getClass();
            str = (String) entry.getKey();
            ny9Var = (ny9) entry.getValue();
        } while (!vu5.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return ny9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005a A[Catch: all -> 0x0079, TryCatch #1 {all -> 0x0079, blocks: (B:3:0x0023, B:5:0x002a, B:8:0x0030, B:9:0x0053, B:11:0x005a, B:12:0x0061, B:14:0x0068, B:21:0x003c, B:23:0x0042, B:25:0x0048), top: B:2:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0068 A[Catch: all -> 0x0079, TRY_LEAVE, TryCatch #1 {all -> 0x0079, blocks: (B:3:0x0023, B:5:0x002a, B:8:0x0030, B:9:0x0053, B:11:0x005a, B:12:0x0061, B:14:0x0068, B:21:0x003c, B:23:0x0042, B:25:0x0048), top: B:2:0x0023 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(AttributeSet attributeSet, int i) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = (CompoundButton) this.f;
        Context context = compoundButton.getContext();
        int[] iArr = m69.m;
        gs9 s = gs9.s(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) s.c;
        lmc.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) s.c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(vwd.a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(s.j(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(ks3.b(typedArray.getInt(3, -1), null));
                }
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(vwd.a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
        } finally {
            s.x();
        }
    }

    public final void f(String str, ny9 ny9Var) {
        Object obj;
        ny9Var.getClass();
        hx9 hx9Var = (hx9) this.f;
        ex9 h = hx9Var.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            ex9 ex9Var = new ex9(str, ny9Var);
            hx9Var.d++;
            ex9 ex9Var2 = hx9Var.b;
            if (ex9Var2 == null) {
                hx9Var.a = ex9Var;
                hx9Var.b = ex9Var;
            } else {
                ex9Var2.c = ex9Var;
                ex9Var.d = ex9Var2;
                hx9Var.b = ex9Var;
            }
            obj = null;
        }
        if (((ny9) obj) == null) {
            return;
        }
        ue6.j("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (!this.e) {
            qmb.g("Can not perform this action after onSaveInstanceState");
            return;
        }
        oa9 oa9Var = (oa9) this.b;
        if (oa9Var == null) {
            oa9Var = new oa9(this);
        }
        this.b = oa9Var;
        try {
            r56.class.getDeclaredConstructor(null);
            oa9 oa9Var2 = (oa9) this.b;
            if (oa9Var2 != null) {
                oa9Var2.a.add(r56.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + r56.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public no() {
        this.f = new hx9();
        this.e = true;
    }
}
