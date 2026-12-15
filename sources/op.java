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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
            prb.b("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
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

    public final r2a d() {
        String str;
        r2a r2aVar;
        Iterator it = ((l1a) this.f).iterator();
        do {
            h1a h1aVar = (h1a) it;
            if (!h1aVar.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) h1aVar.next();
            entry.getClass();
            str = (String) entry.getKey();
            r2aVar = (r2a) entry.getValue();
        } while (!dy5.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return r2aVar;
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
        int[] iArr = ya9.m;
        bn9 v = bn9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        rrc.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(e2e.a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(v.m(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(bu3.b(typedArray.getInt(3, -1), null));
                }
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(e2e.a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
        } finally {
            v.z();
        }
    }

    public final void f(String str, r2a r2aVar) {
        Object obj;
        r2aVar.getClass();
        l1a l1aVar = (l1a) this.f;
        i1a h = l1aVar.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            i1a i1aVar = new i1a(str, r2aVar);
            l1aVar.d++;
            i1a i1aVar2 = l1aVar.b;
            if (i1aVar2 == null) {
                l1aVar.a = i1aVar;
                l1aVar.b = i1aVar;
            } else {
                i1aVar2.c = i1aVar;
                i1aVar.d = i1aVar2;
                l1aVar.b = i1aVar;
            }
            obj = null;
        }
        if (((r2a) obj) == null) {
            return;
        }
        gi6.j("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (!this.e) {
            prb.b("Can not perform this action after onSaveInstanceState");
            return;
        }
        ye9 ye9Var = (ye9) this.b;
        if (ye9Var == null) {
            ye9Var = new ye9(this);
        }
        this.b = ye9Var;
        try {
            d96.class.getDeclaredConstructor(null);
            ye9 ye9Var2 = (ye9) this.b;
            if (ye9Var2 != null) {
                ye9Var2.a.add(d96.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + d96.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public op() {
        this.f = new l1a();
        this.e = true;
    }
}
