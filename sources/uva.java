// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class uva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny0[] b;
    public final /* synthetic */ nyc c;
    public final /* synthetic */ long d;

    public /* synthetic */ uva(ny0[] ny0VarArr, long j, nyc nycVar) {
        this.a = (byte) 3;
        this.b = ny0VarArr;
        this.d = j;
        this.c = nycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        nyc nycVar = this.c;
        ny0[] ny0VarArr = this.b;
        switch (b) {
            case 0:
                ny0VarArr[0].dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if ((nycVar.flags & TLObject.FLAG_13) == 0) {
                        T.presentFragment(ku1.ra(j));
                        break;
                    } else {
                        T.presentFragment(ku1.qa(nycVar.giveaway_post_id, j));
                        break;
                    }
                }
                break;
            case 1:
                ny0VarArr[0].dismiss();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    if ((nycVar.flags & TLObject.FLAG_13) == 0) {
                        T2.presentFragment(ku1.ra(j));
                        break;
                    } else {
                        T2.presentFragment(ku1.qa(nycVar.giveaway_post_id, j));
                        break;
                    }
                }
                break;
            case 2:
                ny0VarArr[0].dismiss();
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    if ((nycVar.flags & TLObject.FLAG_13) == 0) {
                        T3.presentFragment(ku1.ra(j));
                        break;
                    } else {
                        T3.presentFragment(ku1.qa(nycVar.giveaway_post_id, j));
                        break;
                    }
                }
                break;
            case 3:
                ny0VarArr[0].dismiss();
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", -j);
                    bundle.putInt("message_id", nycVar.msg_id);
                    T4.presentFragment(new ku1(bundle));
                    break;
                }
                break;
            default:
                ny0VarArr[0].dismiss();
                e T5 = LaunchActivity.T();
                if (T5 != null) {
                    if ((nycVar.flags & TLObject.FLAG_13) == 0) {
                        T5.presentFragment(ku1.ra(j));
                        break;
                    } else {
                        T5.presentFragment(ku1.qa(nycVar.giveaway_post_id, j));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ uva(ny0[] ny0VarArr, nyc nycVar, long j, byte b) {
        this.a = b;
        this.b = ny0VarArr;
        this.c = nycVar;
        this.d = j;
    }
}
