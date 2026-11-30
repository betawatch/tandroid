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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class oo {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public /* synthetic */ oo(TextView textView) {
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
        no noVar = (no) this.f;
        Drawable checkMarkDrawable = noVar.getCheckMarkDrawable();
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
                    mutate.setState(noVar.getDrawableState());
                }
                noVar.setCheckMarkDrawable(mutate);
            }
        }
    }

    public final Bundle c(String str) {
        if (!this.d) {
            wtb.i("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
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

    public final dw9 d() {
        String str;
        dw9 dw9Var;
        Iterator it = ((xu9) this.f).iterator();
        do {
            tu9 tu9Var = (tu9) it;
            if (!tu9Var.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) tu9Var.next();
            entry.getClass();
            str = (String) entry.getKey();
            dw9Var = (dw9) entry.getValue();
        } while (!us5.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return dw9Var;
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
        int[] iArr = e49.m;
        uq9 v = uq9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        zjc.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(vtd.a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(v.k(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(mr3.b(typedArray.getInt(3, -1), null));
                }
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(vtd.a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
        } finally {
            v.y();
        }
    }

    public final void f(String str, dw9 dw9Var) {
        Object obj;
        dw9Var.getClass();
        xu9 xu9Var = (xu9) this.f;
        uu9 h = xu9Var.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            uu9 uu9Var = new uu9(str, dw9Var);
            xu9Var.d++;
            uu9 uu9Var2 = xu9Var.b;
            if (uu9Var2 == null) {
                xu9Var.a = uu9Var;
                xu9Var.b = uu9Var;
            } else {
                uu9Var2.c = uu9Var;
                uu9Var.d = uu9Var2;
                xu9Var.b = uu9Var;
            }
            obj = null;
        }
        if (((dw9) obj) == null) {
            return;
        }
        kr5.i("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (!this.e) {
            wtb.i("Can not perform this action after onSaveInstanceState");
            return;
        }
        g89 g89Var = (g89) this.b;
        if (g89Var == null) {
            g89Var = new g89(this);
        }
        this.b = g89Var;
        try {
            q36.class.getDeclaredConstructor(null);
            g89 g89Var2 = (g89) this.b;
            if (g89Var2 != null) {
                g89Var2.a.add(q36.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + q36.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public oo() {
        this.f = new xu9();
        this.e = true;
    }
}
