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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nq {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public /* synthetic */ nq(TextView textView) {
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
        mq mqVar = (mq) this.f;
        Drawable checkMarkDrawable = mqVar.getCheckMarkDrawable();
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
                    mutate.setState(mqVar.getDrawableState());
                }
                mqVar.setCheckMarkDrawable(mutate);
            }
        }
    }

    public final Bundle c(String str) {
        if (!this.d) {
            ujd.b("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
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

    public final qaa d() {
        String str;
        qaa qaaVar;
        Iterator it = ((h9a) this.f).iterator();
        do {
            d9a d9aVar = (d9a) it;
            if (!d9aVar.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) d9aVar.next();
            entry.getClass();
            str = (String) entry.getKey();
            qaaVar = (qaa) entry.getValue();
        } while (!g46.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return qaaVar;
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
        int[] iArr = li9.m;
        sg8 T = sg8.T(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) T.c;
        dme.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) T.c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(gxf.a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(T.H(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(sx3.b(typedArray.getInt(3, -1), null));
                }
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(gxf.a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
        } finally {
            T.X();
        }
    }

    public final void f(String str, qaa qaaVar) {
        Object obj;
        qaaVar.getClass();
        h9a h9aVar = (h9a) this.f;
        e9a c = h9aVar.c(str);
        if (c != null) {
            obj = c.b;
        } else {
            e9a e9aVar = new e9a(str, qaaVar);
            h9aVar.d++;
            e9a e9aVar2 = h9aVar.b;
            if (e9aVar2 == null) {
                h9aVar.a = e9aVar;
                h9aVar.b = e9aVar;
            } else {
                e9aVar2.c = e9aVar;
                e9aVar.d = e9aVar2;
                h9aVar.b = e9aVar;
            }
            obj = null;
        }
        if (((qaa) obj) == null) {
            return;
        }
        no6.j("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (!this.e) {
            ujd.b("Can not perform this action after onSaveInstanceState");
            return;
        }
        lm9 lm9Var = (lm9) this.b;
        if (lm9Var == null) {
            lm9Var = new lm9(this);
        }
        this.b = lm9Var;
        try {
            jf6.class.getDeclaredConstructor(null);
            lm9 lm9Var2 = (lm9) this.b;
            if (lm9Var2 != null) {
                lm9Var2.a.add(jf6.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + jf6.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public nq() {
        this.f = new h9a();
        this.e = true;
    }
}
