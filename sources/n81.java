// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class n81 extends i81 {
    public final ArrayList n;
    public final /* synthetic */ v81 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n81(v81 v81Var) {
        super(v81Var, 2);
        this.r = v81Var;
        this.n = new ArrayList();
    }

    @Override // i81, h81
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
            arrayList.add(new ws6(0, ((o81) arrayList2.get(i)).d.a.getPath(), 0, ((o81) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        View view = ue9Var.a;
        m81 m81Var = (m81) view;
        vla vlaVar = (vla) m81Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        b81 b81Var = ((o81) arrayList.get(i)).d;
        boolean z = b81Var == view.getTag();
        boolean z2 = i != arrayList.size() - 1;
        view.setTag(b81Var);
        File file = b81Var.a;
        long lastModified = file.lastModified();
        String M0 = b81Var.h == 5 ? ag6.M0(2131753926, null) : file.getName();
        String s = ag6.s(lastModified / 1000, true);
        String name = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : null;
        vlaVar.d(M0, s, substring != null ? substring.toUpperCase() : null, null, 0, z2);
        if (!z) {
            vlaVar.setPhoto(file.getPath());
        }
        vlaVar.getImageView().setRoundRadius(pl.M(b81Var.h == 5 ? 20.0f : 4.0f));
        m81Var.d = z2;
        m81Var.c.setText(pl.j0(b81Var.c, false, false));
        m81Var.a.a(this.r.h.j.contains(b81Var), z);
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        m81 m81Var = new m81(this, viewGroup.getContext(), (byte) 0);
        m81Var.e = (byte) 2;
        m81Var.b.addView(new vla(3, null, viewGroup.getContext()));
        return new dd9(m81Var);
    }
}
