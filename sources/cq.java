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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
            fce.b("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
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

    public final ot9 d() {
        String str;
        ot9 ot9Var;
        Iterator it = ((es9) this.f).iterator();
        do {
            as9 as9Var = (as9) it;
            if (!as9Var.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) as9Var.next();
            entry.getClass();
            str = (String) entry.getKey();
            ot9Var = (ot9) entry.getValue();
        } while (!mt5.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return ot9Var;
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
        int[] iArr = i39.m;
        lu6 J0 = lu6.J0(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) J0.c;
        eqf.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) J0.c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(a1h.a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(J0.C0(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(tr3.b(typedArray.getInt(3, -1), null));
                }
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(a1h.a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
        } finally {
            J0.O0();
        }
    }

    public final void f(String str, ot9 ot9Var) {
        Object obj;
        ot9Var.getClass();
        es9 es9Var = (es9) this.f;
        bs9 c = es9Var.c(str);
        if (c != null) {
            obj = c.b;
        } else {
            bs9 bs9Var = new bs9(str, ot9Var);
            es9Var.d++;
            bs9 bs9Var2 = es9Var.b;
            if (bs9Var2 == null) {
                es9Var.a = bs9Var;
                es9Var.b = bs9Var;
            } else {
                bs9Var2.c = bs9Var;
                bs9Var.d = bs9Var2;
                es9Var.b = bs9Var;
            }
            obj = null;
        }
        if (((ot9) obj) == null) {
            return;
        }
        ld6.l("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (!this.e) {
            fce.b("Can not perform this action after onSaveInstanceState");
            return;
        }
        x69 x69Var = (x69) this.b;
        if (x69Var == null) {
            x69Var = new x69(this);
        }
        this.b = x69Var;
        try {
            x36.class.getDeclaredConstructor(null);
            x69 x69Var2 = (x69) this.b;
            if (x69Var2 != null) {
                x69Var2.a.add(x36.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + x36.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public cq() {
        this.f = new es9();
        this.e = true;
    }
}
