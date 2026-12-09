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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class np {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public /* synthetic */ np(TextView textView) {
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
        mp mpVar = (mp) this.f;
        Drawable checkMarkDrawable = mpVar.getCheckMarkDrawable();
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
                    mutate.setState(mpVar.getDrawableState());
                }
                mpVar.setCheckMarkDrawable(mutate);
            }
        }
    }

    public final Bundle c(String str) {
        if (!this.d) {
            bqb.d("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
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

    public final r1a d() {
        String str;
        r1a r1aVar;
        Iterator it = ((l0a) this.f).iterator();
        do {
            h0a h0aVar = (h0a) it;
            if (!h0aVar.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) h0aVar.next();
            entry.getClass();
            str = (String) entry.getKey();
            r1aVar = (r1a) entry.getValue();
        } while (!hx5.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return r1aVar;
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
        int[] iArr = da9.m;
        kv9 v = kv9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        aqc.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(i0e.a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(v.l(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(nt3.b(typedArray.getInt(3, -1), null));
                }
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(i0e.a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
        } finally {
            v.y();
        }
    }

    public final void f(String str, r1a r1aVar) {
        Object obj;
        r1aVar.getClass();
        l0a l0aVar = (l0a) this.f;
        i0a h = l0aVar.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            i0a i0aVar = new i0a(str, r1aVar);
            l0aVar.d++;
            i0a i0aVar2 = l0aVar.b;
            if (i0aVar2 == null) {
                l0aVar.a = i0aVar;
                l0aVar.b = i0aVar;
            } else {
                i0aVar2.c = i0aVar;
                i0aVar.d = i0aVar2;
                l0aVar.b = i0aVar;
            }
            obj = null;
        }
        if (((r1a) obj) == null) {
            return;
        }
        jh6.j("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (!this.e) {
            bqb.d("Can not perform this action after onSaveInstanceState");
            return;
        }
        ce9 ce9Var = (ce9) this.b;
        if (ce9Var == null) {
            ce9Var = new ce9(this);
        }
        this.b = ce9Var;
        try {
            h86.class.getDeclaredConstructor(null);
            ce9 ce9Var2 = (ce9) this.b;
            if (ce9Var2 != null) {
                ce9Var2.a.add(h86.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + h86.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public np() {
        this.f = new l0a();
        this.e = true;
    }
}
