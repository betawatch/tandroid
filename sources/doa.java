// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class doa extends mh3 {
    public final /* synthetic */ eoa b5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public doa(eoa eoaVar, Context context) {
        super(context, true);
        this.b5 = eoaVar;
    }

    @Override // mh3
    public final boolean Z() {
        return false;
    }

    @Override // mh3
    public final boolean getIsPinned() {
        eoa eoaVar = this.b5;
        ArrayList arrayList = eoaVar.f;
        yla ylaVar = eoaVar.s;
        if (ylaVar == null || ylaVar.getAdapter() != eoaVar) {
            return false;
        }
        eoaVar.s.getClass();
        int S = RecyclerView.S(this);
        if (S < 0 || S >= arrayList.size()) {
            return false;
        }
        return ((wy9) arrayList.get(S)).b;
    }
}
