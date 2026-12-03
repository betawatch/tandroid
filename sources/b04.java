// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class b04 extends o04 {
    public final /* synthetic */ o04 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b04(o04 o04Var, e eVar, Context context, stb stbVar, ArrayList arrayList) {
        super(eVar, context, stbVar, arrayList);
        this.M1 = o04Var;
    }

    @Override // o04
    public final void B0() {
        this.M1.dismiss();
    }
}
