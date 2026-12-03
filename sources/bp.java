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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class bp {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public /* synthetic */ bp(TextView textView) {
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
        ap apVar = (ap) this.f;
        Drawable checkMarkDrawable = apVar.getCheckMarkDrawable();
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
                    mutate.setState(apVar.getDrawableState());
                }
                apVar.setCheckMarkDrawable(mutate);
            }
        }
    }

    public final Bundle c(String str) {
        if (!this.d) {
            knb.g("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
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

    public final ez9 d() {
        String str;
        ez9 ez9Var;
        Iterator it = ((yx9) this.f).iterator();
        do {
            ux9 ux9Var = (ux9) it;
            if (!ux9Var.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) ux9Var.next();
            entry.getClass();
            str = (String) entry.getKey();
            ez9Var = (ez9) entry.getValue();
        } while (!qv5.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return ez9Var;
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
        int[] iArr = g79.m;
        ys9 v = ys9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        knc.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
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
                    compoundButton.setButtonTintMode(et3.b(typedArray.getInt(3, -1), null));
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

    public final void f(String str, ez9 ez9Var) {
        Object obj;
        ez9Var.getClass();
        yx9 yx9Var = (yx9) this.f;
        vx9 h = yx9Var.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            vx9 vx9Var = new vx9(str, ez9Var);
            yx9Var.d++;
            vx9 vx9Var2 = yx9Var.b;
            if (vx9Var2 == null) {
                yx9Var.a = vx9Var;
                yx9Var.b = vx9Var;
            } else {
                vx9Var2.c = vx9Var;
                vx9Var.d = vx9Var2;
                yx9Var.b = vx9Var;
            }
            obj = null;
        }
        if (((ez9) obj) == null) {
            return;
        }
        pf6.i("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (!this.e) {
            knb.g("Can not perform this action after onSaveInstanceState");
            return;
        }
        hb9 hb9Var = (hb9) this.b;
        if (hb9Var == null) {
            hb9Var = new hb9(this);
        }
        this.b = hb9Var;
        try {
            m66.class.getDeclaredConstructor(null);
            hb9 hb9Var2 = (hb9) this.b;
            if (hb9Var2 != null) {
                hb9Var2.a.add(m66.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + m66.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public bp() {
        this.f = new yx9();
        this.e = true;
    }
}
