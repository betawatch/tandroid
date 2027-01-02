// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kq4 implements LayoutInflater.Factory2 {
    public final uq4 a;

    public kq4(uq4 uq4Var) {
        this.a = uq4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        hr4 g;
        boolean equals = wp4.class.getName().equals(str);
        uq4 uq4Var = this.a;
        if (equals) {
            return new wp4(context, attributeSet, uq4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g39.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = sp4.class.isAssignableFrom(oq4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    sp4 C = resourceId != -1 ? uq4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = uq4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = uq4Var.C(id);
                    }
                    if (C == null) {
                        oq4 H = uq4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.H = true;
                        C.R = resourceId != 0 ? resourceId : id;
                        C.S = id;
                        C.T = string;
                        C.I = true;
                        C.N = uq4Var;
                        up4 up4Var = uq4Var.w;
                        C.O = up4Var;
                        Context context2 = up4Var.b;
                        C.Y = true;
                        if ((up4Var == null ? null : up4Var.a) != null) {
                            C.Y = true;
                        }
                        g = uq4Var.a(C);
                        if (uq4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.I) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.I = true;
                        C.N = uq4Var;
                        up4 up4Var2 = uq4Var.w;
                        C.O = up4Var2;
                        Context context3 = up4Var2.b;
                        C.Y = true;
                        if ((up4Var2 == null ? null : up4Var2.a) != null) {
                            C.Y = true;
                        }
                        g = uq4Var.g(C);
                        if (uq4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    ir4 ir4Var = jr4.a;
                    jr4.b(new zq4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    jr4.a(C).getClass();
                    C.Z = viewGroup;
                    g.j();
                    g.i();
                    fce.b(tm6.p("Fragment ", attributeValue, " did not create a view."));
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
