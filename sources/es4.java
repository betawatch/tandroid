// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class es4 implements LayoutInflater.Factory2 {
    public final os4 a;

    public es4(os4 os4Var) {
        this.a = os4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        bt4 g;
        boolean equals = qr4.class.getName().equals(str);
        os4 os4Var = this.a;
        if (equals) {
            return new qr4(context, attributeSet, os4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t69.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = mr4.class.isAssignableFrom(is4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    mr4 C = resourceId != -1 ? os4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = os4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = os4Var.C(id);
                    }
                    if (C == null) {
                        is4 H = os4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.H = true;
                        C.R = resourceId != 0 ? resourceId : id;
                        C.S = id;
                        C.T = string;
                        C.I = true;
                        C.N = os4Var;
                        or4 or4Var = os4Var.w;
                        C.O = or4Var;
                        Context context2 = or4Var.b;
                        C.Y = true;
                        if ((or4Var == null ? null : or4Var.a) != null) {
                            C.Y = true;
                        }
                        g = os4Var.a(C);
                        if (os4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.I) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.I = true;
                        C.N = os4Var;
                        or4 or4Var2 = os4Var.w;
                        C.O = or4Var2;
                        Context context3 = or4Var2.b;
                        C.Y = true;
                        if ((or4Var2 == null ? null : or4Var2.a) != null) {
                            C.Y = true;
                        }
                        g = os4Var.g(C);
                        if (os4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    ct4 ct4Var = dt4.a;
                    dt4.b(new ts4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    dt4.a(C).getClass();
                    C.Z = viewGroup;
                    g.j();
                    g.i();
                    une.b(zo6.o("Fragment ", attributeValue, " did not create a view."));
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
