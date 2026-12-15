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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class op {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public /* synthetic */ op(TextView textView) {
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
        np npVar = (np) this.f;
        Drawable checkMarkDrawable = npVar.getCheckMarkDrawable();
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
                    mutate.setState(npVar.getDrawableState());
                }
                npVar.setCheckMarkDrawable(mutate);
            }
        }
    }

    public final Bundle c(String str) {
        if (!this.d) {
            trb.b("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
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

    public final s2a d() {
        String str;
        s2a s2aVar;
        Iterator it = ((m1a) this.f).iterator();
        do {
            i1a i1aVar = (i1a) it;
            if (!i1aVar.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) i1aVar.next();
            entry.getClass();
            str = (String) entry.getKey();
            s2aVar = (s2a) entry.getValue();
        } while (!ey5.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return s2aVar;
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
        int[] iArr = za9.m;
        cn9 v = cn9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        trc.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(g2e.a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(v.m(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(cu3.b(typedArray.getInt(3, -1), null));
                }
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(g2e.a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
        } finally {
            v.z();
        }
    }

    public final void f(String str, s2a s2aVar) {
        Object obj;
        s2aVar.getClass();
        m1a m1aVar = (m1a) this.f;
        j1a h = m1aVar.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            j1a j1aVar = new j1a(str, s2aVar);
            m1aVar.d++;
            j1a j1aVar2 = m1aVar.b;
            if (j1aVar2 == null) {
                m1aVar.a = j1aVar;
                m1aVar.b = j1aVar;
            } else {
                j1aVar2.c = j1aVar;
                j1aVar.d = j1aVar2;
                m1aVar.b = j1aVar;
            }
            obj = null;
        }
        if (((s2a) obj) == null) {
            return;
        }
        hi6.j("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (!this.e) {
            trb.b("Can not perform this action after onSaveInstanceState");
            return;
        }
        ze9 ze9Var = (ze9) this.b;
        if (ze9Var == null) {
            ze9Var = new ze9(this);
        }
        this.b = ze9Var;
        try {
            e96.class.getDeclaredConstructor(null);
            ze9 ze9Var2 = (ze9) this.b;
            if (ze9Var2 != null) {
                ze9Var2.a.add(e96.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + e96.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public op() {
        this.f = new m1a();
        this.e = true;
    }
}
