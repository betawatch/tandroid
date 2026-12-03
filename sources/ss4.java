// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ss4 implements LayoutInflater.Factory2 {
    public final ct4 a;

    public ss4(ct4 ct4Var) {
        this.a = ct4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        pt4 g;
        boolean equals = ds4.class.getName().equals(str);
        ct4 ct4Var = this.a;
        if (equals) {
            return new ds4(context, attributeSet, ct4Var);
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
                    z = zr4.class.isAssignableFrom(ws4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    zr4 C = resourceId != -1 ? ct4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = ct4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = ct4Var.C(id);
                    }
                    if (C == null) {
                        ws4 H = ct4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.E = true;
                        C.O = resourceId != 0 ? resourceId : id;
                        C.P = id;
                        C.Q = string;
                        C.F = true;
                        C.K = ct4Var;
                        bs4 bs4Var = ct4Var.w;
                        C.L = bs4Var;
                        Context context2 = bs4Var.b;
                        C.V = true;
                        if ((bs4Var == null ? null : bs4Var.a) != null) {
                            C.V = true;
                        }
                        g = ct4Var.a(C);
                        if (ct4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.F) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.F = true;
                        C.K = ct4Var;
                        bs4 bs4Var2 = ct4Var.w;
                        C.L = bs4Var2;
                        Context context3 = bs4Var2.b;
                        C.V = true;
                        if ((bs4Var2 == null ? null : bs4Var2.a) != null) {
                            C.V = true;
                        }
                        g = ct4Var.g(C);
                        if (ct4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    qt4 qt4Var = rt4.a;
                    rt4.b(new ht4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    rt4.a(C).getClass();
                    C.W = viewGroup;
                    g.j();
                    g.i();
                    knb.g(jg4.y("Fragment ", attributeValue, " did not create a view."));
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
