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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cq {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public /* synthetic */ cq(TextView textView) {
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
        bq bqVar = (bq) this.f;
        Drawable checkMarkDrawable = bqVar.getCheckMarkDrawable();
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
                    mutate.setState(bqVar.getDrawableState());
                }
                bqVar.setCheckMarkDrawable(mutate);
            }
        }
    }

    public final Bundle c(String str) {
        if (!this.d) {
            une.b("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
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

    public final wx9 d() {
        String str;
        wx9 wx9Var;
        Iterator it = ((mw9) this.f).iterator();
        do {
            iw9 iw9Var = (iw9) it;
            if (!iw9Var.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) iw9Var.next();
            entry.getClass();
            str = (String) entry.getKey();
            wx9Var = (wx9) entry.getValue();
        } while (!lv5.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return wx9Var;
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
        int[] iArr = v69.m;
        c27 I = c27.I(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) I.c;
        fqf.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) I.c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(h1h.a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(I.A(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(dt3.b(typedArray.getInt(3, -1), null));
                }
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(h1h.a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
        } finally {
            I.N();
        }
    }

    public final void f(String str, wx9 wx9Var) {
        Object obj;
        wx9Var.getClass();
        mw9 mw9Var = (mw9) this.f;
        jw9 c = mw9Var.c(str);
        if (c != null) {
            obj = c.b;
        } else {
            jw9 jw9Var = new jw9(str, wx9Var);
            mw9Var.d++;
            jw9 jw9Var2 = mw9Var.b;
            if (jw9Var2 == null) {
                mw9Var.a = jw9Var;
                mw9Var.b = jw9Var;
            } else {
                jw9Var2.c = jw9Var;
                jw9Var.d = jw9Var2;
                mw9Var.b = jw9Var;
            }
            obj = null;
        }
        if (((wx9) obj) == null) {
            return;
        }
        qf6.j("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (!this.e) {
            une.b("Can not perform this action after onSaveInstanceState");
            return;
        }
        na9 na9Var = (na9) this.b;
        if (na9Var == null) {
            na9Var = new na9(this);
        }
        this.b = na9Var;
        try {
            c66.class.getDeclaredConstructor(null);
            na9 na9Var2 = (na9) this.b;
            if (na9Var2 != null) {
                na9Var2.a.add(c66.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + c66.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public cq() {
        this.f = new mw9();
        this.e = true;
    }
}
