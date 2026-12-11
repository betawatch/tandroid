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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
            xpb.d("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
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

    public final i1a d() {
        String str;
        i1a i1aVar;
        Iterator it = ((c0a) this.f).iterator();
        do {
            yz9 yz9Var = (yz9) it;
            if (!yz9Var.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) yz9Var.next();
            entry.getClass();
            str = (String) entry.getKey();
            i1aVar = (i1a) entry.getValue();
        } while (!fx5.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return i1aVar;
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
        int[] iArr = u99.m;
        op9 v = op9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        qpc.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(b0e.a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(v.l(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(lt3.b(typedArray.getInt(3, -1), null));
                }
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(b0e.a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
        } finally {
            v.y();
        }
    }

    public final void f(String str, i1a i1aVar) {
        Object obj;
        i1aVar.getClass();
        c0a c0aVar = (c0a) this.f;
        zz9 h = c0aVar.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            zz9 zz9Var = new zz9(str, i1aVar);
            c0aVar.d++;
            zz9 zz9Var2 = c0aVar.b;
            if (zz9Var2 == null) {
                c0aVar.a = zz9Var;
                c0aVar.b = zz9Var;
            } else {
                zz9Var2.c = zz9Var;
                zz9Var.d = zz9Var2;
                c0aVar.b = zz9Var;
            }
            obj = null;
        }
        if (((i1a) obj) == null) {
            return;
        }
        ih6.i("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (!this.e) {
            xpb.d("Can not perform this action after onSaveInstanceState");
            return;
        }
        td9 td9Var = (td9) this.b;
        if (td9Var == null) {
            td9Var = new td9(this);
        }
        this.b = td9Var;
        try {
            f86.class.getDeclaredConstructor(null);
            td9 td9Var2 = (td9) this.b;
            if (td9Var2 != null) {
                td9Var2.a.add(f86.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + f86.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public np() {
        this.f = new c0a();
        this.e = true;
    }
}
