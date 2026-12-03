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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ap {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public /* synthetic */ ap(TextView textView) {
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
        zo zoVar = (zo) this.f;
        Drawable checkMarkDrawable = zoVar.getCheckMarkDrawable();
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
                    mutate.setState(zoVar.getDrawableState());
                }
                zoVar.setCheckMarkDrawable(mutate);
            }
        }
    }

    public final Bundle c(String str) {
        if (!this.d) {
            jnb.g("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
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

    public final dz9 d() {
        String str;
        dz9 dz9Var;
        Iterator it = ((xx9) this.f).iterator();
        do {
            tx9 tx9Var = (tx9) it;
            if (!tx9Var.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) tx9Var.next();
            entry.getClass();
            str = (String) entry.getKey();
            dz9Var = (dz9) entry.getValue();
        } while (!ov5.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return dz9Var;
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
        int[] iArr = f79.m;
        xs9 v = xs9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        jnc.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(vxd.a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(v.n(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(dt3.b(typedArray.getInt(3, -1), null));
                }
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(vxd.a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
        } finally {
            v.y();
        }
    }

    public final void f(String str, dz9 dz9Var) {
        Object obj;
        dz9Var.getClass();
        xx9 xx9Var = (xx9) this.f;
        ux9 h = xx9Var.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            ux9 ux9Var = new ux9(str, dz9Var);
            xx9Var.d++;
            ux9 ux9Var2 = xx9Var.b;
            if (ux9Var2 == null) {
                xx9Var.a = ux9Var;
                xx9Var.b = ux9Var;
            } else {
                ux9Var2.c = ux9Var;
                ux9Var.d = ux9Var2;
                xx9Var.b = ux9Var;
            }
            obj = null;
        }
        if (((dz9) obj) == null) {
            return;
        }
        nf6.i("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (!this.e) {
            jnb.g("Can not perform this action after onSaveInstanceState");
            return;
        }
        gb9 gb9Var = (gb9) this.b;
        if (gb9Var == null) {
            gb9Var = new gb9(this);
        }
        this.b = gb9Var;
        try {
            k66.class.getDeclaredConstructor(null);
            gb9 gb9Var2 = (gb9) this.b;
            if (gb9Var2 != null) {
                gb9Var2.a.add(k66.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + k66.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public ap() {
        this.f = new xx9();
        this.e = true;
    }
}
