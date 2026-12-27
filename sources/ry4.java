// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ry4 implements LayoutInflater.Factory2 {
    public final bz4 a;

    public ry4(bz4 bz4Var) {
        this.a = bz4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        oz4 g;
        boolean equals = cy4.class.getName().equals(str);
        bz4 bz4Var = this.a;
        if (equals) {
            return new cy4(context, attributeSet, bz4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, jj9.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = yx4.class.isAssignableFrom(vy4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    yx4 C = resourceId != -1 ? bz4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = bz4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = bz4Var.C(id);
                    }
                    if (C == null) {
                        vy4 H = bz4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.H = true;
                        C.R = resourceId != 0 ? resourceId : id;
                        C.S = id;
                        C.T = string;
                        C.I = true;
                        C.N = bz4Var;
                        ay4 ay4Var = bz4Var.w;
                        C.O = ay4Var;
                        Context context2 = ay4Var.b;
                        C.Y = true;
                        if ((ay4Var == null ? null : ay4Var.a) != null) {
                            C.Y = true;
                        }
                        g = bz4Var.a(C);
                        if (bz4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.I) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.I = true;
                        C.N = bz4Var;
                        ay4 ay4Var2 = bz4Var.w;
                        C.O = ay4Var2;
                        Context context3 = ay4Var2.b;
                        C.Y = true;
                        if ((ay4Var2 == null ? null : ay4Var2.a) != null) {
                            C.Y = true;
                        }
                        g = bz4Var.g(C);
                        if (bz4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    pz4 pz4Var = qz4.a;
                    qz4.b(new gz4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    qz4.a(C).getClass();
                    C.Z = viewGroup;
                    g.j();
                    g.i();
                    dld.b(qz6.n("Fragment ", attributeValue, " did not create a view."));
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
