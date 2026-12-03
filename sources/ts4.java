// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ts4 implements LayoutInflater.Factory2 {
    public final dt4 a;

    public ts4(dt4 dt4Var) {
        this.a = dt4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        qt4 g;
        boolean equals = es4.class.getName().equals(str);
        dt4 dt4Var = this.a;
        if (equals) {
            return new es4(context, attributeSet, dt4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e79.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = as4.class.isAssignableFrom(xs4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    as4 C = resourceId != -1 ? dt4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = dt4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = dt4Var.C(id);
                    }
                    if (C == null) {
                        xs4 H = dt4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.E = true;
                        C.O = resourceId != 0 ? resourceId : id;
                        C.P = id;
                        C.Q = string;
                        C.F = true;
                        C.K = dt4Var;
                        cs4 cs4Var = dt4Var.w;
                        C.L = cs4Var;
                        Context context2 = cs4Var.b;
                        C.V = true;
                        if ((cs4Var == null ? null : cs4Var.a) != null) {
                            C.V = true;
                        }
                        g = dt4Var.a(C);
                        if (dt4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.F) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.F = true;
                        C.K = dt4Var;
                        cs4 cs4Var2 = dt4Var.w;
                        C.L = cs4Var2;
                        Context context3 = cs4Var2.b;
                        C.V = true;
                        if ((cs4Var2 == null ? null : cs4Var2.a) != null) {
                            C.V = true;
                        }
                        g = dt4Var.g(C);
                        if (dt4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    rt4 rt4Var = st4.a;
                    st4.b(new it4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    st4.a(C).getClass();
                    C.W = viewGroup;
                    g.j();
                    g.i();
                    knb.g(en4.x("Fragment ", attributeValue, " did not create a view."));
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
