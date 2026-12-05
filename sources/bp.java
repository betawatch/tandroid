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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
            xob.c("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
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

    public final l0a d() {
        String str;
        l0a l0aVar;
        Iterator it = ((fz9) this.f).iterator();
        do {
            bz9 bz9Var = (bz9) it;
            if (!bz9Var.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) bz9Var.next();
            entry.getClass();
            str = (String) entry.getKey();
            l0aVar = (l0a) entry.getValue();
        } while (!yv5.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return l0aVar;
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
        int[] iArr = p89.m;
        du9 u = du9.u(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) u.c;
        zoc.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) u.c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(lzd.a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(u.j(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(ft3.b(typedArray.getInt(3, -1), null));
                }
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(lzd.a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
        } finally {
            u.x();
        }
    }

    public final void f(String str, l0a l0aVar) {
        Object obj;
        l0aVar.getClass();
        fz9 fz9Var = (fz9) this.f;
        cz9 h = fz9Var.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            cz9 cz9Var = new cz9(str, l0aVar);
            fz9Var.d++;
            cz9 cz9Var2 = fz9Var.b;
            if (cz9Var2 == null) {
                fz9Var.a = cz9Var;
                fz9Var.b = cz9Var;
            } else {
                cz9Var2.c = cz9Var;
                cz9Var.d = cz9Var2;
                fz9Var.b = cz9Var;
            }
            obj = null;
        }
        if (((l0a) obj) == null) {
            return;
        }
        zf6.i("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (!this.e) {
            xob.c("Can not perform this action after onSaveInstanceState");
            return;
        }
        pc9 pc9Var = (pc9) this.b;
        if (pc9Var == null) {
            pc9Var = new pc9(this);
        }
        this.b = pc9Var;
        try {
            v66.class.getDeclaredConstructor(null);
            pc9 pc9Var2 = (pc9) this.b;
            if (pc9Var2 != null) {
                pc9Var2.a.add(v66.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + v66.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public bp() {
        this.f = new fz9();
        this.e = true;
    }
}
