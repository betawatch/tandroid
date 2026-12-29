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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class aq {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public /* synthetic */ aq(TextView textView) {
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
        zp zpVar = (zp) this.f;
        Drawable checkMarkDrawable = zpVar.getCheckMarkDrawable();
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
                    mutate.setState(zpVar.getDrawableState());
                }
                zpVar.setCheckMarkDrawable(mutate);
            }
        }
    }

    public final Bundle c(String str) {
        if (!this.d) {
            rfe.b("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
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

    public final u3a d() {
        String str;
        u3a u3aVar;
        Iterator it = ((k2a) this.f).iterator();
        do {
            g2a g2aVar = (g2a) it;
            if (!g2aVar.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) g2aVar.next();
            entry.getClass();
            str = (String) entry.getKey();
            u3aVar = (u3a) entry.getValue();
        } while (!vy5.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return u3aVar;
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
        int[] iArr = dc9.m;
        cc7 L = cc7.L(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) L.c;
        cif.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) L.c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(wsg.a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(L.x(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(tu3.b(typedArray.getInt(3, -1), null));
                }
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(wsg.a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
        } finally {
            L.Q();
        }
    }

    public final void f(String str, u3a u3aVar) {
        Object obj;
        u3aVar.getClass();
        k2a k2aVar = (k2a) this.f;
        h2a c = k2aVar.c(str);
        if (c != null) {
            obj = c.b;
        } else {
            h2a h2aVar = new h2a(str, u3aVar);
            k2aVar.d++;
            h2a h2aVar2 = k2aVar.b;
            if (h2aVar2 == null) {
                k2aVar.a = h2aVar;
                k2aVar.b = h2aVar;
            } else {
                h2aVar2.c = h2aVar;
                h2aVar.d = h2aVar2;
                k2aVar.b = h2aVar;
            }
            obj = null;
        }
        if (((u3a) obj) == null) {
            return;
        }
        ej6.j("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (!this.e) {
            rfe.b("Can not perform this action after onSaveInstanceState");
            return;
        }
        yf9 yf9Var = (yf9) this.b;
        if (yf9Var == null) {
            yf9Var = new yf9(this);
        }
        this.b = yf9Var;
        try {
            n96.class.getDeclaredConstructor(null);
            yf9 yf9Var2 = (yf9) this.b;
            if (yf9Var2 != null) {
                yf9Var2.a.add(n96.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + n96.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public aq() {
        this.f = new k2a();
        this.e = true;
    }
}
