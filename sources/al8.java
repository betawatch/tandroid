// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.PollVotesAlert$UserCell;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class al8 extends v79 {
    public final /* synthetic */ byte r;
    public final Context s;
    public final /* synthetic */ KeyEvent.Callback w;

    public /* synthetic */ al8(KeyEvent.Callback callback, Context context, byte b) {
        this.r = b;
        this.w = callback;
        this.s = context;
    }

    @Override // i79
    public final String F(int i) {
        byte b = this.r;
        return null;
    }

    @Override // i79
    public final void G(a89 a89Var, float f, int[] iArr) {
        switch (this.r) {
            case 0:
                iArr[0] = 0;
                iArr[1] = 0;
                break;
            default:
                iArr[0] = 0;
                iArr[1] = 0;
                break;
        }
    }

    @Override // v79
    public final int M(int i) {
        byte b = this.r;
        KeyEvent.Callback callback = this.w;
        switch (b) {
            case 0:
                if (i == 0) {
                    return 1;
                }
                dl8 dl8Var = (dl8) ((el8) callback).v1.get(i - 1);
                return dl8Var.b() + 1 + ((!TextUtils.isEmpty(dl8Var.c) || dl8Var.e) ? 1 : 0);
            default:
                pga[] pgaVarArr = ((yga) callback).i1;
                if ((pgaVarArr[3].c.size() == 0 && !pgaVarArr[3].g) || i >= pgaVarArr[3].c.size()) {
                    return 1;
                }
                pga pgaVar = pgaVarArr[3];
                return ((ArrayList) pgaVar.d.get(pgaVar.c.get(i))).size() + (i != 0 ? 1 : 0);
        }
    }

    @Override // v79
    public final Object O(int i, int i2) {
        int i3;
        switch (this.r) {
            case 0:
                ArrayList arrayList = ((el8) this.w).v1;
                if (i == 0) {
                    return 293145;
                }
                int i4 = i - 1;
                if (i2 == 0) {
                    return -928312;
                }
                if (i4 < 0 || i4 >= arrayList.size() || (i3 = i2 - 1) >= ((dl8) arrayList.get(i4)).b()) {
                    return -182734;
                }
                return Integer.valueOf(Objects.hash(Long.valueOf(pth.n(((ofc) ((dl8) arrayList.get(i4)).b.get(i3)).peer))));
            default:
                return null;
        }
    }

    @Override // v79
    public final int P(int i, int i2) {
        byte b = this.r;
        KeyEvent.Callback callback = this.w;
        switch (b) {
            case 0:
                if (i != 0) {
                    if (i2 != 0) {
                        if (i2 - 1 < ((dl8) ((el8) callback).v1.get(i - 1)).b()) {
                        }
                    }
                }
                break;
            default:
                pga[] pgaVarArr = ((yga) callback).i1;
                if (pgaVarArr[3].c.size() != 0 || pgaVarArr[3].g) {
                    if (i < pgaVarArr[3].c.size()) {
                        if (i == 0 || i2 != 0) {
                        }
                    }
                }
                break;
        }
        return 3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        if (r5[1] != false) goto L14;
     */
    @Override // v79
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        byte b = this.r;
        KeyEvent.Callback callback = this.w;
        int i = 1;
        switch (b) {
            case 0:
                return ((el8) callback).v1.size() + 1;
            default:
                pga[] pgaVarArr = ((yga) callback).i1;
                if (pgaVarArr[3].c.size() == 0 && !pgaVarArr[3].g) {
                    return 1;
                }
                int size = pgaVarArr[3].c.size();
                if (!pgaVarArr[3].c.isEmpty()) {
                    boolean[] zArr = pgaVarArr[3].i;
                    if (zArr[0]) {
                        break;
                    }
                    return i + size;
                }
                i = 0;
                return i + size;
        }
    }

    @Override // v79
    public final View T(int i, View view) {
        ArrayList<wcc> arrayList;
        String str;
        a9c a9cVar;
        byte b = this.r;
        Context context = this.s;
        KeyEvent.Callback callback = this.w;
        int i2 = 0;
        switch (b) {
            case 0:
                el8 el8Var = (el8) callback;
                aoc aocVar = el8Var.r1;
                n57 n57Var = el8Var.q1;
                View zk8Var = view == null ? new zk8(this, context) : view;
                zk8 zk8Var2 = (zk8) zk8Var;
                if (i == 0) {
                    zk8Var2.setAlpha(0.0f);
                } else {
                    zk8Var.setAlpha(1.0f);
                    dl8 dl8Var = (dl8) el8Var.v1.get(i - 1);
                    int size = aocVar.answers.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size) {
                            boc bocVar = aocVar.answers.get(i3);
                            if (!Arrays.equals(bocVar.option, dl8Var.d) || ((bl8) el8Var.u1.get(dl8Var)) == null) {
                                i3++;
                            } else {
                                h1d h1dVar = bocVar.text;
                                if (n57Var != null && n57Var.M2 && (a9cVar = n57Var.k) != null && a9cVar.translatedPoll != null) {
                                    while (true) {
                                        if (i2 < n57Var.k.translatedPoll.b.size()) {
                                            boc bocVar2 = (boc) n57Var.k.translatedPoll.b.get(i2);
                                            if (Arrays.equals(bocVar2.option, bocVar.option)) {
                                                h1dVar = bocVar2.text;
                                            } else {
                                                i2++;
                                            }
                                        }
                                    }
                                }
                                if (h1dVar == null) {
                                    str = "";
                                    arrayList = null;
                                } else {
                                    String str2 = h1dVar.text;
                                    arrayList = h1dVar.entities;
                                    str = str2;
                                }
                                zk8Var2.a(str, arrayList, el8Var.A0(dl8Var.d), dl8Var.a, dl8Var.a(), false);
                                zk8Var2.setTag(R.id.object_tag, dl8Var);
                            }
                        }
                    }
                }
                return zk8Var;
            default:
                yga ygaVar = (yga) callback;
                pga[] pgaVarArr = ygaVar.i1;
                View u85Var = view == null ? new u85(28, ygaVar.u1, context) : view;
                if (i == 0) {
                    u85Var.setAlpha(0.0f);
                } else if (i < pgaVarArr[3].c.size()) {
                    u85Var.setAlpha(1.0f);
                    ((u85) u85Var).setText(md6.e0(((n57) ((ArrayList) pgaVarArr[3].d.get((String) pgaVarArr[3].c.get(i))).get(0)).k.date, false));
                }
                return u85Var;
        }
    }

    @Override // v79
    public final boolean V(int i, int i2, z89 z89Var) {
        ArrayList arrayList;
        byte b = this.r;
        KeyEvent.Callback callback = this.w;
        switch (b) {
            case 0:
                if (i == 0 || i2 == 0 || ((arrayList = ((el8) callback).y1) != null && !arrayList.isEmpty())) {
                    break;
                }
            default:
                pga[] pgaVarArr = ((yga) callback).i1;
                if ((pgaVarArr[3].c.size() == 0 && !pgaVarArr[3].g) || (i != 0 && i2 == 0)) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // v79
    public final void W(int i, int i2, z89 z89Var) {
        ArrayList arrayList;
        String str;
        a9c a9cVar;
        byte b = this.r;
        KeyEvent.Callback callback = this.w;
        int i3 = 0;
        switch (b) {
            case 0:
                el8 el8Var = (el8) callback;
                aoc aocVar = el8Var.r1;
                ArrayList arrayList2 = el8Var.v1;
                n57 n57Var = el8Var.q1;
                int i4 = z89Var.f;
                View view = z89Var.a;
                if (i4 != 2) {
                    if (i4 == 3) {
                        dl8 dl8Var = (dl8) arrayList2.get(i - 1);
                        ((wre) view).o(R.drawable.arrow_more, md6.G(dl8Var.a - dl8Var.b(), "ShowVotes", new Object[0]), false);
                        break;
                    }
                } else {
                    zk8 zk8Var = (zk8) view;
                    dl8 dl8Var2 = (dl8) arrayList2.get(i - 1);
                    ArrayList arrayList3 = dl8Var2.b;
                    byte[] bArr = dl8Var2.d;
                    int size = aocVar.answers.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        boc bocVar = aocVar.answers.get(i5);
                        if (Arrays.equals(bocVar.option, bArr) && ((bl8) el8Var.u1.get(dl8Var2)) != null) {
                            h1d h1dVar = bocVar.text;
                            if (n57Var != null && n57Var.M2 && (a9cVar = n57Var.k) != null && a9cVar.translatedPoll != null) {
                                while (true) {
                                    if (i3 < n57Var.k.translatedPoll.b.size()) {
                                        boc bocVar2 = (boc) n57Var.k.translatedPoll.b.get(i3);
                                        if (Arrays.equals(bocVar2.option, bocVar.option)) {
                                            h1dVar = bocVar2.text;
                                        } else {
                                            i3++;
                                        }
                                    }
                                }
                            }
                            if (h1dVar == null) {
                                str = "";
                                arrayList = null;
                            } else {
                                String str2 = h1dVar.text;
                                arrayList = h1dVar.entities;
                                str = str2;
                            }
                            zk8Var.a(str, arrayList, el8Var.A0(bArr), dl8Var2.a, dl8Var2.a(), false);
                            zk8Var.setTag(R.id.object_tag, dl8Var2);
                            break;
                        }
                    }
                    break;
                }
                break;
            default:
                yga ygaVar = (yga) callback;
                pga[] pgaVarArr = ygaVar.i1;
                int i6 = z89Var.f;
                View view2 = z89Var.a;
                if (i6 != 6 && i6 != 5) {
                    ArrayList arrayList4 = (ArrayList) pgaVarArr[3].d.get((String) pgaVarArr[3].c.get(i));
                    int i7 = z89Var.f;
                    if (i7 == 3) {
                        n57 n57Var2 = (n57) arrayList4.get(0);
                        if (view2 instanceof u85) {
                            ((u85) view2).setText(md6.e0(n57Var2.k.date, false));
                            break;
                        }
                    } else if (i7 == 4) {
                        if (i != 0) {
                            i2--;
                        }
                        if ((view2 instanceof dea) && i2 >= 0 && i2 < arrayList4.size()) {
                            dea deaVar = (dea) view2;
                            n57 n57Var3 = (n57) arrayList4.get(i2);
                            deaVar.H = i2 != arrayList4.size() - 1 || (i == pgaVarArr[3].c.size() - 1 && pgaVarArr[3].g);
                            deaVar.e();
                            deaVar.f0 = n57Var3;
                            deaVar.requestLayout();
                            if (ygaVar.r1) {
                                deaVar.f(ygaVar.S0[(n57.E0(n57Var3.k) > ygaVar.c1 ? 1 : (n57.E0(n57Var3.k) == ygaVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(n57Var3.j1()) >= 0, !ygaVar.U0);
                                break;
                            } else {
                                deaVar.f(false, !ygaVar.U0);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        u85 u85Var;
        byte b = this.r;
        KeyEvent.Callback callback = this.w;
        Context context = this.s;
        switch (b) {
            case 0:
                el8 el8Var = (el8) callback;
                View view2 = el8Var.w1;
                if (i == 0) {
                    view = new PollVotesAlert$UserCell(el8Var, context);
                } else if (i == 1) {
                    ViewParent parent = view2.getParent();
                    view = view2;
                    if (parent != null) {
                        ((ViewGroup) view2.getParent()).removeView(view2);
                        view = view2;
                    }
                } else if (i != 2) {
                    wre wreVar = new wre(23, context, true);
                    wreVar.setOffsetFromImage(65);
                    fwe.h(eve.b5, el8Var.K0, wreVar);
                    wreVar.g(eve.H6, eve.k6);
                    view = wreVar;
                } else {
                    View zk8Var = new zk8(this, context);
                    zk8Var.setTag(-33024);
                    view = zk8Var;
                }
                return new k79(view);
            default:
                yga ygaVar = (yga) callback;
                ave aveVar = ygaVar.u1;
                if (i == 3) {
                    u85Var = new u85(28, aveVar, context);
                } else if (i == 4) {
                    dea deaVar = new dea(0, aveVar, context);
                    deaVar.setDelegate(ygaVar.J1);
                    u85Var = deaVar;
                } else {
                    if (i == 5) {
                        pj G = yga.G(3, ygaVar.c1, aveVar, context);
                        G.setLayoutParams(new l89(-1, -1));
                        return new k79(G);
                    }
                    fl4 fl4Var = new fl4(context, aveVar);
                    fl4Var.setIsSingleCell(true);
                    fl4Var.x = false;
                    fl4Var.setViewType(5);
                    u85Var = fl4Var;
                }
                return tm6.k(u85Var, u85Var, -1, -2);
        }
    }

    @Override // d89
    public final void y(z89 z89Var) {
        switch (this.r) {
            case 0:
                el8 el8Var = (el8) this.w;
                if (z89Var.f == 0) {
                    int b = z89Var.b();
                    int S = S(b);
                    int Q = Q(b) - 1;
                    PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) z89Var.a;
                    dl8 dl8Var = (dl8) el8Var.v1.get(S - 1);
                    ofc ofcVar = (ofc) dl8Var.b.get(Q);
                    TLObject f2 = rd7.w1(el8Var.a).f2(pth.n(ofcVar.peer));
                    int i = ofcVar.date;
                    boolean z = (Q == dl8Var.b() - 1 && TextUtils.isEmpty(dl8Var.c) && !dl8Var.e) ? false : true;
                    vf0 vf0Var = pollVotesAlert$UserCell.a;
                    nka nkaVar = pollVotesAlert$UserCell.b;
                    if (f2 instanceof w8d) {
                        pollVotesAlert$UserCell.h = (w8d) f2;
                        pollVotesAlert$UserCell.n = null;
                    } else if (f2 instanceof jlb) {
                        pollVotesAlert$UserCell.n = (jlb) f2;
                        pollVotesAlert$UserCell.h = null;
                    } else {
                        pollVotesAlert$UserCell.h = null;
                        pollVotesAlert$UserCell.n = null;
                    }
                    long j = i;
                    pollVotesAlert$UserCell.d.setText(md6.D0().o0().format(1000 * j));
                    pollVotesAlert$UserCell.c.setText(md6.r(j, true));
                    pollVotesAlert$UserCell.s = z;
                    pollVotesAlert$UserCell.x = f2 == null;
                    pollVotesAlert$UserCell.w = Q;
                    if (f2 == null) {
                        nkaVar.l("", false);
                        vf0Var.setImageDrawable(null);
                    } else {
                        md0 md0Var = pollVotesAlert$UserCell.e;
                        w8d w8dVar = pollVotesAlert$UserCell.h;
                        if (w8dVar != null) {
                            md0Var.p(w8dVar);
                            x9d x9dVar = pollVotesAlert$UserCell.h.status;
                        } else {
                            jlb jlbVar = pollVotesAlert$UserCell.n;
                            if (jlbVar != null) {
                                md0Var.o(jlbVar);
                            }
                        }
                        w8d w8dVar2 = pollVotesAlert$UserCell.h;
                        if (w8dVar2 != null) {
                            String r = hif.r(w8dVar2);
                            pollVotesAlert$UserCell.r = r;
                            pollVotesAlert$UserCell.r = b50.f(nkaVar, r, false, null, 0);
                        } else {
                            jlb jlbVar2 = pollVotesAlert$UserCell.n;
                            if (jlbVar2 != null) {
                                String str = jlbVar2.title;
                                pollVotesAlert$UserCell.r = str;
                                pollVotesAlert$UserCell.r = b50.f(nkaVar, str, false, null, 0);
                            } else {
                                pollVotesAlert$UserCell.r = "";
                            }
                        }
                        nkaVar.l(pollVotesAlert$UserCell.r, false);
                        u38 u38Var = pollVotesAlert$UserCell.f;
                        w8d w8dVar3 = pollVotesAlert$UserCell.h;
                        jlb jlbVar3 = pollVotesAlert$UserCell.n;
                        int i2 = eve.t9;
                        el8 el8Var2 = pollVotesAlert$UserCell.I;
                        eo eoVar = el8.K1;
                        nkaVar.i(u38Var.m0(w8dVar3, jlbVar3, eve.u0(i2, el8Var2.K0), false));
                        jlb jlbVar4 = pollVotesAlert$UserCell.n;
                        if (jlbVar4 != null) {
                            vf0Var.h(jlbVar4, md0Var);
                        } else {
                            w8d w8dVar4 = pollVotesAlert$UserCell.h;
                            if (w8dVar4 != null) {
                                vf0Var.h(w8dVar4, md0Var);
                            } else {
                                vf0Var.setImageDrawable(md0Var);
                            }
                        }
                    }
                    ArrayList arrayList = pollVotesAlert$UserCell.H;
                    if (arrayList == null) {
                        if (!pollVotesAlert$UserCell.x) {
                            pollVotesAlert$UserCell.y = 0.0f;
                            break;
                        }
                    } else {
                        Property property = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(vf0Var, (Property<vf0, Float>) property, 0.0f, 1.0f));
                        pollVotesAlert$UserCell.H.add(ObjectAnimator.ofFloat(nkaVar, (Property<nka, Float>) property, 0.0f, 1.0f));
                        pollVotesAlert$UserCell.H.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, el8.K1, 1.0f, 0.0f));
                        break;
                    }
                }
                break;
        }
    }
}
