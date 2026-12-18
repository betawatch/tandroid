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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pp {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public /* synthetic */ pp(TextView textView) {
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
        op opVar = (op) this.f;
        Drawable checkMarkDrawable = opVar.getCheckMarkDrawable();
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
                    mutate.setState(opVar.getDrawableState());
                }
                opVar.setCheckMarkDrawable(mutate);
            }
        }
    }

    public final Bundle c(String str) {
        if (!this.d) {
            wzb.b("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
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

    public final jaa d() {
        String str;
        jaa jaaVar;
        Iterator it = ((a9a) this.f).iterator();
        do {
            w8a w8aVar = (w8a) it;
            if (!w8aVar.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) w8aVar.next();
            entry.getClass();
            str = (String) entry.getKey();
            jaaVar = (jaa) entry.getValue();
        } while (!j36.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return jaaVar;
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
        int[] iArr = wh9.m;
        e29 T = e29.T(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) T.c;
        c2d.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) T.c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(tce.a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(T.D(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(sw3.b(typedArray.getInt(3, -1), null));
                }
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(tce.a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
        } finally {
            T.X();
        }
    }

    public final void f(String str, jaa jaaVar) {
        Object obj;
        jaaVar.getClass();
        a9a a9aVar = (a9a) this.f;
        x8a f = a9aVar.f(str);
        if (f != null) {
            obj = f.b;
        } else {
            x8a x8aVar = new x8a(str, jaaVar);
            a9aVar.d++;
            x8a x8aVar2 = a9aVar.b;
            if (x8aVar2 == null) {
                a9aVar.a = x8aVar;
                a9aVar.b = x8aVar;
            } else {
                x8aVar2.c = x8aVar;
                x8aVar.d = x8aVar2;
                a9aVar.b = x8aVar;
            }
            obj = null;
        }
        if (((jaa) obj) == null) {
            return;
        }
        nn6.k("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (!this.e) {
            wzb.b("Can not perform this action after onSaveInstanceState");
            return;
        }
        wl9 wl9Var = (wl9) this.b;
        if (wl9Var == null) {
            wl9Var = new wl9(this);
        }
        this.b = wl9Var;
        try {
            ke6.class.getDeclaredConstructor(null);
            wl9 wl9Var2 = (wl9) this.b;
            if (wl9Var2 != null) {
                wl9Var2.a.add(ke6.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + ke6.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public pp() {
        this.f = new a9a();
        this.e = true;
    }
}
