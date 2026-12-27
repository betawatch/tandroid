// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hs3 {
    public static final gs3 c = new gs3(null, 0, null, true);
    public final int a;
    public int b = -1;

    public hs3(int i) {
        this.a = i;
        try {
            wp7.w1(i).U1().b();
        } catch (Exception unused) {
        }
    }

    public final void a(gs3 gs3Var, String str, fs3 fs3Var) {
        b();
        boolean z = gs3Var.d;
        TL_aicompose.AiComposeTone aiComposeTone = gs3Var.c;
        if (!z && aiComposeTone == null && gs3Var.e == null) {
            an.h3(new ag3(fs3Var, (byte) 18));
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        n2d n2dVar = new n2d();
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        n2dVar.text = tL_textWithEntities;
        String str2 = gs3Var.e;
        if (str2 != null) {
            n2dVar.translate_to_lang = str2;
        } else if (gs3Var.d) {
            n2dVar.tone = TL_aicompose.InputAiComposeTone.fromDefault("voice");
        } else {
            n2dVar.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
        }
        boolean[] zArr = new boolean[1];
        an.i3(new o33(this, zArr, fs3Var, (byte) 8), 25000L);
        this.b = ConnectionsManager.getInstance(this.a).sendRequestTyped(n2dVar, new oc((byte) 0), new es3(this, zArr, currentTimeMillis, fs3Var));
    }

    public final void b() {
        if (this.b >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.b, true);
            this.b = -1;
        }
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = wp7.w1(this.a).U1().b;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj;
            if (aiComposeTone != null && !TextUtils.isEmpty(aiComposeTone.title)) {
                arrayList.add(new gs3(aiComposeTone.title, aiComposeTone.emoji_id, aiComposeTone, false));
            }
        }
        return arrayList;
    }
}
