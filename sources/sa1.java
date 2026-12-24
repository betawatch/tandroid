// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sa1 extends na1 {
    public final ArrayList n;
    public final /* synthetic */ ab1 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa1(ab1 ab1Var) {
        super(ab1Var, 2);
        this.r = ab1Var;
        this.n = new ArrayList();
    }

    @Override // na1, ma1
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
            arrayList.add(new a27(0, ((ta1) arrayList2.get(i)).d.a.getPath(), 0, ((ta1) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        View view = vp9Var.a;
        ra1 ra1Var = (ra1) view;
        aya ayaVar = (aya) ra1Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        ga1 ga1Var = ((ta1) arrayList.get(i)).d;
        boolean z = ga1Var == view.getTag();
        boolean z2 = i != arrayList.size() - 1;
        view.setTag(ga1Var);
        File file = ga1Var.a;
        long lastModified = file.lastModified();
        String M0 = ga1Var.h == 5 ? xo6.M0(2131753894, null) : file.getName();
        String s = xo6.s(lastModified / 1000, true);
        String name = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : null;
        ayaVar.d(M0, s, substring != null ? substring.toUpperCase() : null, null, 0, z2);
        if (!z) {
            ayaVar.setPhoto(file.getPath());
        }
        ayaVar.getImageView().setRoundRadius(cn.M(ga1Var.h == 5 ? 20.0f : 4.0f));
        ra1Var.d = z2;
        ra1Var.c.setText(cn.j0(ga1Var.c, false, false));
        ra1Var.a.a(this.r.h.j.contains(ga1Var), z);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        ra1 ra1Var = new ra1(this, viewGroup.getContext(), (byte) 0);
        ra1Var.e = (byte) 2;
        ra1Var.b.addView(new aya(3, null, viewGroup.getContext()));
        return new eo9(ra1Var);
    }
}
