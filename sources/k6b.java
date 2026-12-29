// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class k6b implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject h;
    public final /* synthetic */ TLObject n;
    public final /* synthetic */ Object r;

    public /* synthetic */ k6b(h7b h7bVar, boolean[] zArr, TL_stars.StarGift starGift, boolean z, boolean z2, long j, TLRPC.TL_textWithEntities tL_textWithEntities, mea meaVar) {
        this.e = h7bVar;
        this.f = zArr;
        this.h = starGift;
        this.b = z;
        this.d = z2;
        this.c = j;
        this.n = tL_textWithEntities;
        this.r = meaVar;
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
        y6c y6cVar;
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
                ((h7b) obj3).g((TL_stars.StarGift) tLObject2, this.b, this.d, this.c, (TLRPC.TL_textWithEntities) tLObject, (mea) obj);
                break;
            default:
                rlb rlbVar = (rlb) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                vde vdeVar = (vde) tLObject2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) tLObject;
                vib vibVar = (vib) obj;
                y73 y73Var = rlbVar.a;
                int i4 = rlbVar.c;
                if (!(tLObject3 instanceof y1d)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STORY_LIVE_ALREADY_")) {
                            xjb xjbVar = rlbVar.u0;
                            if (xjbVar != null) {
                                new v41(xjbVar.c, y73Var).g0(tL_error, true);
                                vibVar.run();
                                break;
                            }
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, y73Var, rlbVar.b);
                            String M0 = fj6.M0(2131748462, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            zeVar.X = fj6.M0(2131748463, null);
                            h50.v(null, 2131747363, alertDialog$Builder, null);
                            break;
                        }
                    }
                } else {
                    y1d y1dVar = (y1d) tLObject3;
                    mk7.w1(i4).d4(y1dVar, false);
                    xkb xkbVar = rlbVar.F0;
                    if (xkbVar != null) {
                        xkbVar.destroy(true, null);
                    }
                    ArrayList z0 = mk7.z0(y1dVar, g1d.class);
                    int size = z0.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size) {
                            Object obj4 = z0.get(i5);
                            i5++;
                            g1d g1dVar = (g1d) obj4;
                            i = i3;
                            if (g1dVar.random_id == vdeVar.random_id) {
                                i2 = g1dVar.id;
                            } else {
                                i3 = i;
                            }
                        } else {
                            i = i3;
                            i2 = -1;
                        }
                    }
                    ArrayList z02 = mk7.z0(y1dVar, e1d.class);
                    int size2 = z02.size();
                    int i6 = i;
                    while (i6 < size2) {
                        Object obj5 = z02.get(i6);
                        i6++;
                        TL_stories.StoryItem storyItem2 = ((e1d) obj5).story;
                        if (storyItem2 != null && (storyItem2.id == i2 || i2 == -1)) {
                            storyItem = storyItem2;
                            if (storyItem != null) {
                                TLRPC.MessageMedia messageMedia = storyItem.media;
                                if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                                    y6cVar = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                                    if (y6cVar != null) {
                                        wg6 wg6Var = wg6.Q;
                                        if (wg6Var != null) {
                                            wg6Var.h();
                                            if (wg6.Q != null) {
                                                wg6.Q = null;
                                                ex7 f = ex7.f(i4);
                                                Object[] objArr = new Object[1];
                                                objArr[i] = Long.valueOf(wg6.Q.j());
                                                f.k(ex7.H2, objArr);
                                            }
                                        }
                                        nm.i3(new wk3(rlbVar, this.b, storyItem, this.c, y6cVar, this.d), 100L);
                                        break;
                                    }
                                }
                            }
                            y6cVar = null;
                            if (y6cVar != null) {
                            }
                        }
                    }
                    storyItem = null;
                    if (storyItem != null) {
                    }
                    y6cVar = null;
                    if (y6cVar != null) {
                    }
                }
                break;
        }
    }

    public /* synthetic */ k6b(rlb rlbVar, TLObject tLObject, vde vdeVar, boolean z, long j, boolean z2, TLRPC.TL_error tL_error, vib vibVar) {
        this.e = rlbVar;
        this.f = tLObject;
        this.h = vdeVar;
        this.b = z;
        this.c = j;
        this.d = z2;
        this.n = tL_error;
        this.r = vibVar;
    }
}
