// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dt4 implements LayoutInflater.Factory2 {
    public final pt4 a;

    public dt4(pt4 pt4Var) {
        this.a = pt4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        cu4 g;
        boolean equals = os4.class.getName().equals(str);
        pt4 pt4Var = this.a;
        if (equals) {
            return new os4(context, attributeSet, pt4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, w89.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = ks4.class.isAssignableFrom(it4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    ks4 C = resourceId != -1 ? pt4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = pt4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = pt4Var.C(id);
                    }
                    if (C == null) {
                        it4 H = pt4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.E = true;
                        C.O = resourceId != 0 ? resourceId : id;
                        C.P = id;
                        C.Q = string;
                        C.F = true;
                        C.K = pt4Var;
                        ms4 ms4Var = pt4Var.w;
                        C.L = ms4Var;
                        Context context2 = ms4Var.b;
                        C.V = true;
                        if ((ms4Var == null ? null : ms4Var.a) != null) {
                            C.V = true;
                        }
                        g = pt4Var.a(C);
                        if (pt4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.F) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.F = true;
                        C.K = pt4Var;
                        ms4 ms4Var2 = pt4Var.w;
                        C.L = ms4Var2;
                        Context context3 = ms4Var2.b;
                        C.V = true;
                        if ((ms4Var2 == null ? null : ms4Var2.a) != null) {
                            C.V = true;
                        }
                        g = pt4Var.g(C);
                        if (pt4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    du4 du4Var = eu4.a;
                    eu4.b(new ut4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    eu4.a(C).getClass();
                    C.W = viewGroup;
                    g.j();
                    g.i();
                    fpb.c(xg4.y("Fragment ", attributeValue, " did not create a view."));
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
