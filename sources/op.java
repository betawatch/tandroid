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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
            irb.b("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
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

    public final o2a d() {
        String str;
        o2a o2aVar;
        Iterator it = ((i1a) this.f).iterator();
        do {
            e1a e1aVar = (e1a) it;
            if (!e1aVar.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) e1aVar.next();
            entry.getClass();
            str = (String) entry.getKey();
            o2aVar = (o2a) entry.getValue();
        } while (!by5.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return o2aVar;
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
        int[] iArr = va9.m;
        ym9 v = ym9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        jrc.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(u1e.a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(v.m(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(zt3.b(typedArray.getInt(3, -1), null));
                }
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(u1e.a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
        } finally {
            v.z();
        }
    }

    public final void f(String str, o2a o2aVar) {
        Object obj;
        o2aVar.getClass();
        i1a i1aVar = (i1a) this.f;
        f1a h = i1aVar.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            f1a f1aVar = new f1a(str, o2aVar);
            i1aVar.d++;
            f1a f1aVar2 = i1aVar.b;
            if (f1aVar2 == null) {
                i1aVar.a = f1aVar;
                i1aVar.b = f1aVar;
            } else {
                f1aVar2.c = f1aVar;
                f1aVar.d = f1aVar2;
                i1aVar.b = f1aVar;
            }
            obj = null;
        }
        if (((o2a) obj) == null) {
            return;
        }
        ei6.j("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (!this.e) {
            irb.b("Can not perform this action after onSaveInstanceState");
            return;
        }
        ve9 ve9Var = (ve9) this.b;
        if (ve9Var == null) {
            ve9Var = new ve9(this);
        }
        this.b = ve9Var;
        try {
            b96.class.getDeclaredConstructor(null);
            ve9 ve9Var2 = (ve9) this.b;
            if (ve9Var2 != null) {
                ve9Var2.a.add(b96.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + b96.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public op() {
        this.f = new i1a();
        this.e = true;
    }
}
