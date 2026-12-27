// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ufb implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject h;
    public final /* synthetic */ TLObject n;
    public final /* synthetic */ Object r;

    public /* synthetic */ ufb(sgb sgbVar, boolean[] zArr, TL_stars.StarGift starGift, boolean z, boolean z2, long j, TLRPC.TL_textWithEntities tL_textWithEntities, uma umaVar) {
        this.e = sgbVar;
        this.f = zArr;
        this.h = starGift;
        this.b = z;
        this.d = z2;
        this.c = j;
        this.n = tL_textWithEntities;
        this.r = umaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        TL_stories.StoryItem storyItem;
        TLRPC.InputGroupCall inputGroupCall;
        byte b = this.a;
        Object obj = this.r;
        TLObject tLObject = this.n;
        TLObject tLObject2 = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        int i3 = 0;
        switch (b) {
            case 0:
                ((boolean[]) obj2)[0] = true;
                ((sgb) obj3).g((TL_stars.StarGift) tLObject2, this.b, this.d, this.c, (TLRPC.TL_textWithEntities) tLObject, (uma) obj);
                break;
            default:
                lvb lvbVar = (lvb) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                bjd bjdVar = (bjd) tLObject2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) tLObject;
                tcb tcbVar = (tcb) obj;
                ua3 ua3Var = lvbVar.a;
                int i4 = lvbVar.c;
                if (!(tLObject3 instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STORY_LIVE_ALREADY_")) {
                            ptb ptbVar = lvbVar.u0;
                            if (ptbVar != null) {
                                new x51(ptbVar.c, ua3Var).g0(tL_error, true);
                                tcbVar.run();
                                break;
                            }
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ua3Var, lvbVar.b);
                            String M0 = qo6.M0(2131748465, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            dfVar.X = qo6.M0(2131748466, null);
                            w50.v(null, 2131747396, alertDialog$Builder, null);
                            break;
                        }
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject3;
                    kq7.w1(i4).f4(updates, false);
                    rub rubVar = lvbVar.F0;
                    if (rubVar != null) {
                        rubVar.destroy(true, null);
                    }
                    ArrayList z0 = kq7.z0(updates, kfc.class);
                    int size = z0.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size) {
                            Object obj4 = z0.get(i5);
                            i5++;
                            kfc kfcVar = (kfc) obj4;
                            i = i3;
                            if (kfcVar.random_id == bjdVar.random_id) {
                                i2 = kfcVar.id;
                            } else {
                                i3 = i;
                            }
                        } else {
                            i = i3;
                            i2 = -1;
                        }
                    }
                    ArrayList z02 = kq7.z0(updates, jfc.class);
                    int size2 = z02.size();
                    int i6 = i;
                    while (i6 < size2) {
                        Object obj5 = z02.get(i6);
                        i6++;
                        TL_stories.StoryItem storyItem2 = ((jfc) obj5).story;
                        if (storyItem2 != null && (storyItem2.id == i2 || i2 == -1)) {
                            storyItem = storyItem2;
                            if (storyItem != null) {
                                TLRPC.MessageMedia messageMedia = storyItem.media;
                                if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                                    inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                                    if (inputGroupCall != null) {
                                        ym6 ym6Var = ym6.Q;
                                        if (ym6Var != null) {
                                            ym6Var.h();
                                            if (ym6.Q != null) {
                                                ym6.Q = null;
                                                e38 f = e38.f(i4);
                                                Object[] objArr = new Object[1];
                                                objArr[i] = Long.valueOf(ym6.Q.j());
                                                f.k(e38.H2, objArr);
                                            }
                                        }
                                        an.i3(new tn3(lvbVar, this.b, storyItem, this.c, inputGroupCall, this.d), 100L);
                                        break;
                                    }
                                }
                            }
                            inputGroupCall = null;
                            if (inputGroupCall != null) {
                            }
                        }
                    }
                    storyItem = null;
                    if (storyItem != null) {
                    }
                    inputGroupCall = null;
                    if (inputGroupCall != null) {
                    }
                }
                break;
        }
    }

    public /* synthetic */ ufb(lvb lvbVar, TLObject tLObject, bjd bjdVar, boolean z, long j, boolean z2, TLRPC.TL_error tL_error, tcb tcbVar) {
        this.e = lvbVar;
        this.f = tLObject;
        this.h = bjdVar;
        this.b = z;
        this.c = j;
        this.d = z2;
        this.n = tL_error;
        this.r = tcbVar;
    }
}
