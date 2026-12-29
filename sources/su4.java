// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class su4 implements LayoutInflater.Factory2 {
    public final cv4 a;

    public su4(cv4 cv4Var) {
        this.a = cv4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        pv4 g;
        boolean equals = eu4.class.getName().equals(str);
        cv4 cv4Var = this.a;
        if (equals) {
            return new eu4(context, attributeSet, cv4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bc9.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = au4.class.isAssignableFrom(wu4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    au4 C = resourceId != -1 ? cv4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = cv4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = cv4Var.C(id);
                    }
                    if (C == null) {
                        wu4 H = cv4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.H = true;
                        C.R = resourceId != 0 ? resourceId : id;
                        C.S = id;
                        C.T = string;
                        C.I = true;
                        C.N = cv4Var;
                        cu4 cu4Var = cv4Var.w;
                        C.O = cu4Var;
                        Context context2 = cu4Var.b;
                        C.Y = true;
                        if ((cu4Var == null ? null : cu4Var.a) != null) {
                            C.Y = true;
                        }
                        g = cv4Var.a(C);
                        if (cv4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.I) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.I = true;
                        C.N = cv4Var;
                        cu4 cu4Var2 = cv4Var.w;
                        C.O = cu4Var2;
                        Context context3 = cu4Var2.b;
                        C.Y = true;
                        if ((cu4Var2 == null ? null : cu4Var2.a) != null) {
                            C.Y = true;
                        }
                        g = cv4Var.g(C);
                        if (cv4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    qv4 qv4Var = rv4.a;
                    rv4.b(new hv4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    rv4.a(C).getClass();
                    C.Z = viewGroup;
                    g.j();
                    g.i();
                    rfe.b(zt6.o("Fragment ", attributeValue, " did not create a view."));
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
