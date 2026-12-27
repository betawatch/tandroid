// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class la1 extends ga1 {
    public final ArrayList n;
    public final /* synthetic */ ta1 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la1(ta1 ta1Var) {
        super(ta1Var, 2);
        this.r = ta1Var;
        this.n = new ArrayList();
    }

    @Override // ga1, fa1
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
            arrayList.add(new f17(0, ((ma1) arrayList2.get(i)).d.a.getPath(), 0, ((ma1) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        View view = qo9Var.a;
        ka1 ka1Var = (ka1) view;
        rwa rwaVar = (rwa) ka1Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        z91 z91Var = ((ma1) arrayList.get(i)).d;
        boolean z = z91Var == view.getTag();
        boolean z2 = i != arrayList.size() - 1;
        view.setTag(z91Var);
        File file = z91Var.a;
        long lastModified = file.lastModified();
        String M0 = z91Var.h == 5 ? oo6.M0(2131753894, null) : file.getName();
        String s = oo6.s(lastModified / 1000, true);
        String name = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : null;
        rwaVar.d(M0, s, substring != null ? substring.toUpperCase() : null, null, 0, z2);
        if (!z) {
            rwaVar.setPhoto(file.getPath());
        }
        rwaVar.getImageView().setRoundRadius(an.M(z91Var.h == 5 ? 20.0f : 4.0f));
        ka1Var.d = z2;
        ka1Var.c.setText(an.j0(z91Var.c, false, false));
        ka1Var.a.a(this.r.h.j.contains(z91Var), z);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        ka1 ka1Var = new ka1(this, viewGroup.getContext(), (byte) 0);
        ka1Var.e = (byte) 2;
        ka1Var.b.addView(new rwa(3, null, viewGroup.getContext()));
        return new zm9(ka1Var);
    }
}
