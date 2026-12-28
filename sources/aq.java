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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
            vce.b("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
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

    public final z1a d() {
        String str;
        z1a z1aVar;
        Iterator it = ((r0a) this.f).iterator();
        do {
            n0a n0aVar = (n0a) it;
            if (!n0aVar.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) n0aVar.next();
            entry.getClass();
            str = (String) entry.getKey();
            z1aVar = (z1a) entry.getValue();
        } while (!uy5.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return z1aVar;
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
        int[] iArr = ka9.m;
        wa7 L = wa7.L(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) L.c;
        fef.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) L.c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(ypg.a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(L.x(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(su3.b(typedArray.getInt(3, -1), null));
                }
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(ypg.a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
        } finally {
            L.Q();
        }
    }

    public final void f(String str, z1a z1aVar) {
        Object obj;
        z1aVar.getClass();
        r0a r0aVar = (r0a) this.f;
        o0a c = r0aVar.c(str);
        if (c != null) {
            obj = c.b;
        } else {
            o0a o0aVar = new o0a(str, z1aVar);
            r0aVar.d++;
            o0a o0aVar2 = r0aVar.b;
            if (o0aVar2 == null) {
                r0aVar.a = o0aVar;
                r0aVar.b = o0aVar;
            } else {
                o0aVar2.c = o0aVar;
                o0aVar.d = o0aVar2;
                r0aVar.b = o0aVar;
            }
            obj = null;
        }
        if (((z1a) obj) == null) {
            return;
        }
        ji6.l("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (!this.e) {
            vce.b("Can not perform this action after onSaveInstanceState");
            return;
        }
        ge9 ge9Var = (ge9) this.b;
        if (ge9Var == null) {
            ge9Var = new ge9(this);
        }
        this.b = ge9Var;
        try {
            j96.class.getDeclaredConstructor(null);
            ge9 ge9Var2 = (ge9) this.b;
            if (ge9Var2 != null) {
                ge9Var2.a.add(j96.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + j96.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public aq() {
        this.f = new r0a();
        this.e = true;
    }
}
