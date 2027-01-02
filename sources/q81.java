// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class q81 extends l81 {
    public final ArrayList n;
    public final /* synthetic */ y81 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q81(y81 y81Var) {
        super(y81Var, 2);
        this.r = y81Var;
        this.n = new ArrayList();
    }

    @Override // l81, k81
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
            arrayList.add(new vp6(0, ((r81) arrayList2.get(i)).d.a.getPath(), 0, ((r81) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        View view = z89Var.a;
        p81 p81Var = (p81) view;
        aea aeaVar = (aea) p81Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        e81 e81Var = ((r81) arrayList.get(i)).d;
        boolean z = e81Var == view.getTag();
        boolean z2 = i != arrayList.size() - 1;
        view.setTag(e81Var);
        File file = e81Var.a;
        long lastModified = file.lastModified();
        String M0 = e81Var.h == 5 ? md6.M0(2131753894, null) : file.getName();
        String s = md6.s(lastModified / 1000, true);
        String name = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : null;
        aeaVar.d(M0, s, substring != null ? substring.toUpperCase() : null, null, 0, z2);
        if (!z) {
            aeaVar.setPhoto(file.getPath());
        }
        aeaVar.getImageView().setRoundRadius(pm.M(e81Var.h == 5 ? 20.0f : 4.0f));
        p81Var.d = z2;
        p81Var.c.setText(pm.j0(e81Var.c, false, false));
        p81Var.a.a(this.r.h.j.contains(e81Var), z);
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        p81 p81Var = new p81(this, viewGroup.getContext(), (byte) 0);
        p81Var.e = (byte) 2;
        p81Var.b.addView(new aea(3, null, viewGroup.getContext()));
        return new k79(p81Var);
    }
}
