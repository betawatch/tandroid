// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ma1 extends ha1 {
    public final ArrayList n;
    public final /* synthetic */ ua1 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma1(ua1 ua1Var) {
        super(ua1Var, 2);
        this.r = ua1Var;
        this.n = new ArrayList();
    }

    @Override // ha1, ga1
    public final void F() {
        super.F();
        ArrayList arrayList = this.n;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= arrayList2.size()) {
                return;
            }
            arrayList.add(new t17(0, ((na1) arrayList2.get(i)).d.a.getPath(), 0, ((na1) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        View view = pp9Var.a;
        la1 la1Var = (la1) view;
        rxa rxaVar = (rxa) la1Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        aa1 aa1Var = ((na1) arrayList.get(i)).d;
        boolean z = aa1Var == view.getTag();
        boolean z2 = i != arrayList.size() - 1;
        view.setTag(aa1Var);
        File file = aa1Var.a;
        long lastModified = file.lastModified();
        String M0 = aa1Var.h == 5 ? qo6.M0(2131753894, null) : file.getName();
        String s = qo6.s(lastModified / 1000, true);
        String name = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : null;
        rxaVar.d(M0, s, substring != null ? substring.toUpperCase() : null, null, 0, z2);
        if (!z) {
            rxaVar.setPhoto(file.getPath());
        }
        rxaVar.getImageView().setRoundRadius(an.M(aa1Var.h == 5 ? 20.0f : 4.0f));
        la1Var.d = z2;
        la1Var.c.setText(an.j0(aa1Var.c, false, false));
        la1Var.a.a(this.r.h.j.contains(aa1Var), z);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        la1 la1Var = new la1(this, viewGroup.getContext(), (byte) 0);
        la1Var.e = (byte) 2;
        la1Var.b.addView(new rxa(3, null, viewGroup.getContext()));
        return new yn9(la1Var);
    }
}
