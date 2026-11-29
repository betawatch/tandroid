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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class op {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public /* synthetic */ op(TextView textView) {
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
        np npVar = (np) this.f;
        Drawable checkMarkDrawable = npVar.getCheckMarkDrawable();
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
                    mutate.setState(npVar.getDrawableState());
                }
                npVar.setCheckMarkDrawable(mutate);
            }
        }
    }

    public final Bundle c(String str) {
        if (!this.d) {
            okb.g("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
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

    public final nw9 d() {
        String str;
        nw9 nw9Var;
        Iterator it = ((hv9) this.f).iterator();
        do {
            dv9 dv9Var = (dv9) it;
            if (!dv9Var.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) dv9Var.next();
            entry.getClass();
            str = (String) entry.getKey();
            nw9Var = (nw9) entry.getValue();
        } while (!pt5.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return nw9Var;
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
        int[] iArr = l49.m;
        gq9 v = gq9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        lkc.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(lud.a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(v.n(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(js3.b(typedArray.getInt(3, -1), null));
                }
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(lud.a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
        } finally {
            v.y();
        }
    }

    public final void f(String str, nw9 nw9Var) {
        Object obj;
        nw9Var.getClass();
        hv9 hv9Var = (hv9) this.f;
        ev9 h = hv9Var.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            ev9 ev9Var = new ev9(str, nw9Var);
            hv9Var.d++;
            ev9 ev9Var2 = hv9Var.b;
            if (ev9Var2 == null) {
                hv9Var.a = ev9Var;
                hv9Var.b = ev9Var;
            } else {
                ev9Var2.c = ev9Var;
                ev9Var.d = ev9Var2;
                hv9Var.b = ev9Var;
            }
            obj = null;
        }
        if (((nw9) obj) == null) {
            return;
        }
        no5.i("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (!this.e) {
            okb.g("Can not perform this action after onSaveInstanceState");
            return;
        }
        n89 n89Var = (n89) this.b;
        if (n89Var == null) {
            n89Var = new n89(this);
        }
        this.b = n89Var;
        try {
            l46.class.getDeclaredConstructor(null);
            n89 n89Var2 = (n89) this.b;
            if (n89Var2 != null) {
                n89Var2.a.add(l46.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + l46.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public op() {
        this.f = new hv9();
        this.e = true;
    }
}
