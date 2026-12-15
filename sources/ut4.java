// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ut4 implements LayoutInflater.Factory2 {
    public final fu4 a;

    public ut4(fu4 fu4Var) {
        this.a = fu4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        su4 g;
        boolean equals = ft4.class.getName().equals(str);
        fu4 fu4Var = this.a;
        if (equals) {
            return new ft4(context, attributeSet, fu4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ta9.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = bt4.class.isAssignableFrom(zt4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    bt4 C = resourceId != -1 ? fu4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = fu4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = fu4Var.C(id);
                    }
                    if (C == null) {
                        zt4 H = fu4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.E = true;
                        C.O = resourceId != 0 ? resourceId : id;
                        C.P = id;
                        C.Q = string;
                        C.F = true;
                        C.K = fu4Var;
                        dt4 dt4Var = fu4Var.w;
                        C.L = dt4Var;
                        Context context2 = dt4Var.b;
                        C.V = true;
                        if ((dt4Var == null ? null : dt4Var.a) != null) {
                            C.V = true;
                        }
                        g = fu4Var.a(C);
                        if (fu4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.F) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.F = true;
                        C.K = fu4Var;
                        dt4 dt4Var2 = fu4Var.w;
                        C.L = dt4Var2;
                        Context context3 = dt4Var2.b;
                        C.V = true;
                        if ((dt4Var2 == null ? null : dt4Var2.a) != null) {
                            C.V = true;
                        }
                        g = fu4Var.g(C);
                        if (fu4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    tu4 tu4Var = uu4.a;
                    uu4.b(new ku4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    uu4.a(C).getClass();
                    C.W = viewGroup;
                    g.j();
                    g.i();
                    irb.b(go4.x("Fragment ", attributeValue, " did not create a view."));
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
