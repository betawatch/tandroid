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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gp {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public /* synthetic */ gp(TextView textView) {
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
        fp fpVar = (fp) this.f;
        Drawable checkMarkDrawable = fpVar.getCheckMarkDrawable();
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
                    mutate.setState(fpVar.getDrawableState());
                }
                fpVar.setCheckMarkDrawable(mutate);
            }
        }
    }

    public final Bundle c(String str) {
        if (!this.d) {
            fpb.c("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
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

    public final w0a d() {
        String str;
        w0a w0aVar;
        Iterator it = ((qz9) this.f).iterator();
        do {
            mz9 mz9Var = (mz9) it;
            if (!mz9Var.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) mz9Var.next();
            entry.getClass();
            str = (String) entry.getKey();
            w0aVar = (w0a) entry.getValue();
        } while (!dw5.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return w0aVar;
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
        int[] iArr = y89.m;
        ou9 v = ou9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        gpc.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(pzd.a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(v.n(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(jt3.b(typedArray.getInt(3, -1), null));
                }
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(pzd.a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
        } finally {
            v.y();
        }
    }

    public final void f(String str, w0a w0aVar) {
        Object obj;
        w0aVar.getClass();
        qz9 qz9Var = (qz9) this.f;
        nz9 h = qz9Var.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            nz9 nz9Var = new nz9(str, w0aVar);
            qz9Var.d++;
            nz9 nz9Var2 = qz9Var.b;
            if (nz9Var2 == null) {
                qz9Var.a = nz9Var;
                qz9Var.b = nz9Var;
            } else {
                nz9Var2.c = nz9Var;
                nz9Var.d = nz9Var2;
                qz9Var.b = nz9Var;
            }
            obj = null;
        }
        if (((w0a) obj) == null) {
            return;
        }
        eg6.i("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (!this.e) {
            fpb.c("Can not perform this action after onSaveInstanceState");
            return;
        }
        xc9 xc9Var = (xc9) this.b;
        if (xc9Var == null) {
            xc9Var = new xc9(this);
        }
        this.b = xc9Var;
        try {
            a76.class.getDeclaredConstructor(null);
            xc9 xc9Var2 = (xc9) this.b;
            if (xc9Var2 != null) {
                xc9Var2.a.add(a76.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + a76.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public gp() {
        this.f = new qz9();
        this.e = true;
    }
}
