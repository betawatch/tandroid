// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class tx4 implements LayoutInflater.Factory2 {
    public final dy4 a;

    public tx4(dy4 dy4Var) {
        this.a = dy4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        qy4 g;
        boolean equals = ex4.class.getName().equals(str);
        dy4 dy4Var = this.a;
        if (equals) {
            return new ex4(context, attributeSet, dy4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, uh9.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = ax4.class.isAssignableFrom(xx4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    ax4 C = resourceId != -1 ? dy4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = dy4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = dy4Var.C(id);
                    }
                    if (C == null) {
                        xx4 H = dy4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.H = true;
                        C.R = resourceId != 0 ? resourceId : id;
                        C.S = id;
                        C.T = string;
                        C.I = true;
                        C.N = dy4Var;
                        cx4 cx4Var = dy4Var.w;
                        C.O = cx4Var;
                        Context context2 = cx4Var.b;
                        C.Y = true;
                        if ((cx4Var == null ? null : cx4Var.a) != null) {
                            C.Y = true;
                        }
                        g = dy4Var.a(C);
                        if (dy4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.I) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.I = true;
                        C.N = dy4Var;
                        cx4 cx4Var2 = dy4Var.w;
                        C.O = cx4Var2;
                        Context context3 = cx4Var2.b;
                        C.Y = true;
                        if ((cx4Var2 == null ? null : cx4Var2.a) != null) {
                            C.Y = true;
                        }
                        g = dy4Var.g(C);
                        if (dy4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    ry4 ry4Var = sy4.a;
                    sy4.b(new iy4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    sy4.a(C).getClass();
                    C.Z = viewGroup;
                    g.j();
                    g.i();
                    wzb.b(ny6.m("Fragment ", attributeValue, " did not create a view."));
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
