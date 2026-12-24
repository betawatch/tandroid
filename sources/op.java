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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
            cub.b("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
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

    public final o4a d() {
        String str;
        o4a o4aVar;
        Iterator it = ((h3a) this.f).iterator();
        do {
            d3a d3aVar = (d3a) it;
            if (!d3aVar.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) d3aVar.next();
            entry.getClass();
            str = (String) entry.getKey();
            o4aVar = (o4a) entry.getValue();
        } while (!ry5.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return o4aVar;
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
        int[] iArr = wc9.m;
        on9 G = on9.G(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) G.c;
        cvc.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) G.c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(q5e.a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(G.s(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(fu3.b(typedArray.getInt(3, -1), null));
                }
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(q5e.a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
        } finally {
            G.M();
        }
    }

    public final void f(String str, o4a o4aVar) {
        Object obj;
        o4aVar.getClass();
        h3a h3aVar = (h3a) this.f;
        e3a c = h3aVar.c(str);
        if (c != null) {
            obj = c.b;
        } else {
            e3a e3aVar = new e3a(str, o4aVar);
            h3aVar.d++;
            e3a e3aVar2 = h3aVar.b;
            if (e3aVar2 == null) {
                h3aVar.a = e3aVar;
                h3aVar.b = e3aVar;
            } else {
                e3aVar2.c = e3aVar;
                e3aVar.d = e3aVar2;
                h3aVar.b = e3aVar;
            }
            obj = null;
        }
        if (((o4a) obj) == null) {
            return;
        }
        vi6.i("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (!this.e) {
            cub.b("Can not perform this action after onSaveInstanceState");
            return;
        }
        wg9 wg9Var = (wg9) this.b;
        if (wg9Var == null) {
            wg9Var = new wg9(this);
        }
        this.b = wg9Var;
        try {
            s96.class.getDeclaredConstructor(null);
            wg9 wg9Var2 = (wg9) this.b;
            if (wg9Var2 != null) {
                wg9Var2.a.add(s96.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + s96.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public op() {
        this.f = new h3a();
        this.e = true;
    }
}
