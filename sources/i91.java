// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class i91 extends d91 {
    public final ArrayList n;
    public final /* synthetic */ q91 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i91(q91 q91Var) {
        super(q91Var, 2);
        this.r = q91Var;
        this.n = new ArrayList();
    }

    @Override // d91, c91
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
            arrayList.add(new bw6(0, ((j91) arrayList2.get(i)).d.a.getPath(), 0, ((j91) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        View view = ci9Var.a;
        h91 h91Var = (h91) view;
        cpa cpaVar = (cpa) h91Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        w81 w81Var = ((j91) arrayList.get(i)).d;
        boolean z = w81Var == view.getTag();
        boolean z2 = i != arrayList.size() - 1;
        view.setTag(w81Var);
        File file = w81Var.a;
        long lastModified = file.lastModified();
        String M0 = w81Var.h == 5 ? fj6.M0(2131753894, null) : file.getName();
        String s = fj6.s(lastModified / 1000, true);
        String name = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : null;
        cpaVar.d(M0, s, substring != null ? substring.toUpperCase() : null, null, 0, z2);
        if (!z) {
            cpaVar.setPhoto(file.getPath());
        }
        cpaVar.getImageView().setRoundRadius(nm.M(w81Var.h == 5 ? 20.0f : 4.0f));
        h91Var.d = z2;
        h91Var.c.setText(nm.j0(w81Var.c, false, false));
        h91Var.a.a(this.r.h.j.contains(w81Var), z);
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        h91 h91Var = new h91(this, viewGroup.getContext(), (byte) 0);
        h91Var.e = (byte) 2;
        h91Var.b.addView(new cpa(3, null, viewGroup.getContext()));
        return new mg9(h91Var);
    }
}
