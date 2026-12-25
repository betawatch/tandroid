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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pq {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public /* synthetic */ pq(TextView textView) {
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
        oq oqVar = (oq) this.f;
        Drawable checkMarkDrawable = oqVar.getCheckMarkDrawable();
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
                    mutate.setState(oqVar.getDrawableState());
                }
                oqVar.setCheckMarkDrawable(mutate);
            }
        }
    }

    public final Bundle c(String str) {
        if (!this.d) {
            qac.g("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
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

    public final xaa d() {
        String str;
        xaa xaaVar;
        Iterator it = ((o9a) this.f).iterator();
        do {
            k9a k9aVar = (k9a) it;
            if (!k9aVar.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) k9aVar.next();
            entry.getClass();
            str = (String) entry.getKey();
            xaaVar = (xaa) entry.getValue();
        } while (!n46.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return xaaVar;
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
        int[] iArr = qi9.m;
        xg8 R = xg8.R(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) R.c;
        b3d.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) R.c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(fee.a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(R.D(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(xx3.b(typedArray.getInt(3, -1), null));
                }
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(fee.a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
        } finally {
            R.X();
        }
    }

    public final void f(String str, xaa xaaVar) {
        Object obj;
        xaaVar.getClass();
        o9a o9aVar = (o9a) this.f;
        l9a c = o9aVar.c(str);
        if (c != null) {
            obj = c.b;
        } else {
            l9a l9aVar = new l9a(str, xaaVar);
            o9aVar.d++;
            l9a l9aVar2 = o9aVar.b;
            if (l9aVar2 == null) {
                o9aVar.a = l9aVar;
                o9aVar.b = l9aVar;
            } else {
                l9aVar2.c = l9aVar;
                l9aVar.d = l9aVar2;
                o9aVar.b = l9aVar;
            }
            obj = null;
        }
        if (((xaa) obj) == null) {
            return;
        }
        to6.k("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (!this.e) {
            qac.g("Can not perform this action after onSaveInstanceState");
            return;
        }
        qm9 qm9Var = (qm9) this.b;
        if (qm9Var == null) {
            qm9Var = new qm9(this);
        }
        this.b = qm9Var;
        try {
            qf6.class.getDeclaredConstructor(null);
            qm9 qm9Var2 = (qm9) this.b;
            if (qm9Var2 != null) {
                qm9Var2.a.add(qf6.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + qf6.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public pq() {
        this.f = new o9a();
        this.e = true;
    }
}
