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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
            llb.g("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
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

    public final lx9 d() {
        String str;
        lx9 lx9Var;
        Iterator it = ((fw9) this.f).iterator();
        do {
            bw9 bw9Var = (bw9) it;
            if (!bw9Var.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) bw9Var.next();
            entry.getClass();
            str = (String) entry.getKey();
            lx9Var = (lx9) entry.getValue();
        } while (!xt5.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return lx9Var;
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
        int[] iArr = k59.m;
        er9 v = er9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        hlc.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(svd.a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(v.n(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(pr3.b(typedArray.getInt(3, -1), null));
                }
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(svd.a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
        } finally {
            v.y();
        }
    }

    public final void f(String str, lx9 lx9Var) {
        Object obj;
        lx9Var.getClass();
        fw9 fw9Var = (fw9) this.f;
        cw9 h = fw9Var.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            cw9 cw9Var = new cw9(str, lx9Var);
            fw9Var.d++;
            cw9 cw9Var2 = fw9Var.b;
            if (cw9Var2 == null) {
                fw9Var.a = cw9Var;
                fw9Var.b = cw9Var;
            } else {
                cw9Var2.c = cw9Var;
                cw9Var.d = cw9Var2;
                fw9Var.b = cw9Var;
            }
            obj = null;
        }
        if (((lx9) obj) == null) {
            return;
        }
        wd6.i("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (!this.e) {
            llb.g("Can not perform this action after onSaveInstanceState");
            return;
        }
        m99 m99Var = (m99) this.b;
        if (m99Var == null) {
            m99Var = new m99(this);
        }
        this.b = m99Var;
        try {
            t46.class.getDeclaredConstructor(null);
            m99 m99Var2 = (m99) this.b;
            if (m99Var2 != null) {
                m99Var2.a.add(t46.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + t46.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public oo() {
        this.f = new fw9();
        this.e = true;
    }
}
