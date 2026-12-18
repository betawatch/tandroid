// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class s91 extends m91 {
    public final ArrayList n;
    public final /* synthetic */ aa1 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s91(aa1 aa1Var) {
        super(aa1Var, 2);
        this.r = aa1Var;
        this.n = new ArrayList();
    }

    @Override // m91, l91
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
            arrayList.add(new p07(0, ((t91) arrayList2.get(i)).d.a.getPath(), 0, ((t91) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        View view = co9Var.a;
        r91 r91Var = (r91) view;
        jwa jwaVar = (jwa) r91Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        f91 f91Var = ((t91) arrayList.get(i)).d;
        boolean z = f91Var == view.getTag();
        boolean z2 = i != arrayList.size() - 1;
        view.setTag(f91Var);
        File file = f91Var.a;
        long lastModified = file.lastModified();
        String M0 = f91Var.h == 5 ? on6.M0(2131753926, null) : file.getName();
        String s = on6.s(lastModified / 1000, true);
        String name = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : null;
        jwaVar.d(M0, s, substring != null ? substring.toUpperCase() : null, null, 0, z2);
        if (!z) {
            jwaVar.setPhoto(file.getPath());
        }
        jwaVar.getImageView().setRoundRadius(cm.M(f91Var.h == 5 ? 20.0f : 4.0f));
        r91Var.d = z2;
        r91Var.c.setText(cm.j0(f91Var.c, false, false));
        r91Var.a.a(this.r.h.j.contains(f91Var), z);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        r91 r91Var = new r91(this, viewGroup.getContext(), (byte) 0);
        r91Var.e = (byte) 2;
        r91Var.b.addView(new jwa(3, null, viewGroup.getContext()));
        return new lm9(r91Var);
    }
}
