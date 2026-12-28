// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class h91 extends c91 {
    public final ArrayList n;
    public final /* synthetic */ p91 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h91(p91 p91Var) {
        super(p91Var, 2);
        this.r = p91Var;
        this.n = new ArrayList();
    }

    @Override // c91, b91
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
            arrayList.add(new uu6(0, ((i91) arrayList2.get(i)).d.a.getPath(), 0, ((i91) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        View view = kg9Var.a;
        g91 g91Var = (g91) view;
        hna hnaVar = (hna) g91Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        v81 v81Var = ((i91) arrayList.get(i)).d;
        boolean z = v81Var == view.getTag();
        boolean z2 = i != arrayList.size() - 1;
        view.setTag(v81Var);
        File file = v81Var.a;
        long lastModified = file.lastModified();
        String M0 = v81Var.h == 5 ? ki6.M0(2131753894, null) : file.getName();
        String s = ki6.s(lastModified / 1000, true);
        String name = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : null;
        hnaVar.d(M0, s, substring != null ? substring.toUpperCase() : null, null, 0, z2);
        if (!z) {
            hnaVar.setPhoto(file.getPath());
        }
        hnaVar.getImageView().setRoundRadius(nm.M(v81Var.h == 5 ? 20.0f : 4.0f));
        g91Var.d = z2;
        g91Var.c.setText(nm.j0(v81Var.c, false, false));
        g91Var.a.a(this.r.h.j.contains(v81Var), z);
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        g91 g91Var = new g91(this, viewGroup.getContext(), (byte) 0);
        g91Var.e = (byte) 2;
        g91Var.b.addView(new hna(3, null, viewGroup.getContext()));
        return new ue9(g91Var);
    }
}
