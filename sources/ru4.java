// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ru4 implements LayoutInflater.Factory2 {
    public final bv4 a;

    public ru4(bv4 bv4Var) {
        this.a = bv4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        ov4 g;
        boolean equals = du4.class.getName().equals(str);
        bv4 bv4Var = this.a;
        if (equals) {
            return new du4(context, attributeSet, bv4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ia9.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = zt4.class.isAssignableFrom(vu4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    zt4 C = resourceId != -1 ? bv4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = bv4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = bv4Var.C(id);
                    }
                    if (C == null) {
                        vu4 H = bv4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.H = true;
                        C.R = resourceId != 0 ? resourceId : id;
                        C.S = id;
                        C.T = string;
                        C.I = true;
                        C.N = bv4Var;
                        bu4 bu4Var = bv4Var.w;
                        C.O = bu4Var;
                        Context context2 = bu4Var.b;
                        C.Y = true;
                        if ((bu4Var == null ? null : bu4Var.a) != null) {
                            C.Y = true;
                        }
                        g = bv4Var.a(C);
                        if (bv4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.I) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.I = true;
                        C.N = bv4Var;
                        bu4 bu4Var2 = bv4Var.w;
                        C.O = bu4Var2;
                        Context context3 = bu4Var2.b;
                        C.Y = true;
                        if ((bu4Var2 == null ? null : bu4Var2.a) != null) {
                            C.Y = true;
                        }
                        g = bv4Var.g(C);
                        if (bv4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    pv4 pv4Var = qv4.a;
                    qv4.b(new gv4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    qv4.a(C).getClass();
                    C.Z = viewGroup;
                    g.j();
                    g.i();
                    vce.b(ss6.o("Fragment ", attributeValue, " did not create a view."));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
