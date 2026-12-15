// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class b91 extends v81 {
    public final ArrayList n;
    public final /* synthetic */ j91 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b91(j91 j91Var) {
        super(j91Var, 2);
        this.r = j91Var;
        this.n = new ArrayList();
    }

    @Override // v81, u81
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
            arrayList.add(new wu6(0, ((c91) arrayList2.get(i)).d.a.getPath(), 0, ((c91) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        View view = hh9Var.a;
        a91 a91Var = (a91) view;
        loa loaVar = (loa) a91Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        o81 o81Var = ((c91) arrayList.get(i)).d;
        boolean z = o81Var == view.getTag();
        boolean z2 = i != arrayList.size() - 1;
        view.setTag(o81Var);
        File file = o81Var.a;
        long lastModified = file.lastModified();
        String M0 = o81Var.h == 5 ? ki6.M0(2131753926, null) : file.getName();
        String s = ki6.s(lastModified / 1000, true);
        String name = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : null;
        loaVar.d(M0, s, substring != null ? substring.toUpperCase() : null, null, 0, z2);
        if (!z) {
            loaVar.setPhoto(file.getPath());
        }
        loaVar.getImageView().setRoundRadius(bm.M(o81Var.h == 5 ? 20.0f : 4.0f));
        a91Var.d = z2;
        a91Var.c.setText(bm.j0(o81Var.c, false, false));
        a91Var.a.a(this.r.h.j.contains(o81Var), z);
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        a91 a91Var = new a91(this, viewGroup.getContext(), (byte) 0);
        a91Var.e = (byte) 2;
        a91Var.b.addView(new loa(3, null, viewGroup.getContext()));
        return new qf9(a91Var);
    }
}
