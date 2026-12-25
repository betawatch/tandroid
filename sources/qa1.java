// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qa1 extends la1 {
    public final ArrayList n;
    public final /* synthetic */ ya1 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa1(ya1 ya1Var) {
        super(ya1Var, 2);
        this.r = ya1Var;
        this.n = new ArrayList();
    }

    @Override // la1, ka1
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
            arrayList.add(new l17(0, ((ra1) arrayList2.get(i)).d.a.getPath(), 0, ((ra1) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        View view = vo9Var.a;
        pa1 pa1Var = (pa1) view;
        zwa zwaVar = (zwa) pa1Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        ea1 ea1Var = ((ra1) arrayList.get(i)).d;
        boolean z = ea1Var == view.getTag();
        boolean z2 = i != arrayList.size() - 1;
        view.setTag(ea1Var);
        File file = ea1Var.a;
        long lastModified = file.lastModified();
        String M0 = ea1Var.h == 5 ? uo6.M0(2131753894, null) : file.getName();
        String s = uo6.s(lastModified / 1000, true);
        String name = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : null;
        zwaVar.d(M0, s, substring != null ? substring.toUpperCase() : null, null, 0, z2);
        if (!z) {
            zwaVar.setPhoto(file.getPath());
        }
        zwaVar.getImageView().setRoundRadius(cn.M(ea1Var.h == 5 ? 20.0f : 4.0f));
        pa1Var.d = z2;
        pa1Var.c.setText(cn.j0(ea1Var.c, false, false));
        pa1Var.a.a(this.r.h.j.contains(ea1Var), z);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        pa1 pa1Var = new pa1(this, viewGroup.getContext(), (byte) 0);
        pa1Var.e = (byte) 2;
        pa1Var.b.addView(new zwa(3, null, viewGroup.getContext()));
        return new en9(pa1Var);
    }
}
