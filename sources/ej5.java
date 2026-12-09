// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ej5 extends gf9 {
    public final Context c;
    public final p3a d;
    public cj5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ fj5 x;

    public ej5(fj5 fj5Var, Context context) {
        this.x = fj5Var;
        this.c = context;
        p3a p3aVar = new p3a(true);
        this.d = p3aVar;
        p3aVar.a = new dj5(this);
    }

    @Override // mf9
    public final void A(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof jp6) {
            ((jp6) view).a();
        }
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        View view = ig9Var.a;
        return !((view instanceof jp6) && this.x.V1.contains(Long.valueOf(((jp6) view).getUserId()))) && ig9Var.f == 0;
    }

    @Override // mf9
    public final int b() {
        return this.f;
    }

    @Override // mf9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // mf9
    public final void f() {
        this.f = 1;
        p3a p3aVar = this.d;
        int size = p3aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = p3aVar.e.size();
        if (size2 != 0) {
            int i2 = this.f;
            this.w = i2;
            this.f = size2 + 1 + i2;
        } else {
            this.w = -1;
        }
        int i3 = this.f;
        this.f = i3 + 1;
        this.r = i3;
        super.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x006e  */
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        TLObject tLObject;
        boolean z;
        TLRPC.User X1;
        int size;
        String str;
        boolean z2;
        int size2;
        p3a p3aVar = this.d;
        ArrayList arrayList = p3aVar.e;
        ArrayList arrayList2 = p3aVar.g;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                bb5 bb5Var = (bb5) view;
                if (i == this.s) {
                    bb5Var.setText(kh6.M0(2131752342, null));
                    return;
                } else {
                    if (i == this.w) {
                        bb5Var.setText(kh6.M0(2131749290, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int i3 = this.s;
        if (i3 >= 0 && i > i3) {
            if (i < arrayList2.size() + i3 + 1) {
                tLObject = (TLObject) arrayList2.get((i - this.s) - 1);
                z = tLObject instanceof TLRPC.User;
                fj5 fj5Var = this.x;
                if (z) {
                    X1 = (TLRPC.User) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    X1 = xi7.s1(fj5Var.a).X1(Long.valueOf(pa7.C1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    X1 = xi7.s1(fj5Var.a).X1(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = bkc.p(X1);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = p3aVar.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = p3aVar.c;
                            if (str2.startsWith("@")) {
                                str2 = str2.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "@");
                                spannableStringBuilder2.append((CharSequence) p);
                                int B1 = bm.B1(p, str2);
                                if (B1 != -1) {
                                    int length = str2.length();
                                    if (B1 == 0) {
                                        length++;
                                    } else {
                                        B1++;
                                    }
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(nwb.x0(null, nwb.eh, false)), B1, length + B1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                mf4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = bkc.r(X1);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int B12 = bm.B1(r, str);
                            if (B12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(nwb.x0(null, nwb.eh, false)), B12, str.length() + B12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        jp6 jp6Var = (jp6) view;
                        jp6Var.setTag(Integer.valueOf(i));
                        jp6Var.setCustomImageVisible(fj5Var.V1.contains(Long.valueOf(X1.id)));
                        jp6Var.c(X1, spannableStringBuilder, p, false);
                    }
                    i -= i4;
                }
                str = null;
                z2 = false;
                if (z2) {
                }
                p = null;
                if (str != null) {
                }
                jp6 jp6Var2 = (jp6) view;
                jp6Var2.setTag(Integer.valueOf(i));
                jp6Var2.setCustomImageVisible(fj5Var.V1.contains(Long.valueOf(X1.id)));
                jp6Var2.c(X1, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof TLRPC.User;
                fj5 fj5Var2 = this.x;
                if (z) {
                }
                String p2 = bkc.p(X1);
                size = arrayList2.size();
                if (size != 0) {
                }
                str = null;
                z2 = false;
                if (z2) {
                }
                p2 = null;
                if (str != null) {
                }
                jp6 jp6Var22 = (jp6) view;
                jp6Var22.setTag(Integer.valueOf(i));
                jp6Var22.setCustomImageVisible(fj5Var2.V1.contains(Long.valueOf(X1.id)));
                jp6Var22.c(X1, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof TLRPC.User;
        fj5 fj5Var22 = this.x;
        if (z) {
        }
        String p22 = bkc.p(X1);
        size = arrayList2.size();
        if (size != 0) {
        }
        str = null;
        z2 = false;
        if (z2) {
        }
        p22 = null;
        if (str != null) {
        }
        jp6 jp6Var222 = (jp6) view;
        jp6Var222.setTag(Integer.valueOf(i));
        jp6Var222.setCustomImageVisible(fj5Var22.V1.contains(Long.valueOf(X1.id)));
        jp6Var222.c(X1, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, bb5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        jp6 jp6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? bb5Var = new bb5(context, null);
                lxb.h(nwb.Yg, null, bb5Var);
                bb5Var.setTextColor(nwb.Fh);
                jp6Var = bb5Var;
            } else if (i != 2) {
                jp6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new uf9(-1, bm.M(56.0f)));
                jp6Var = view;
            }
        } else {
            jp6 jp6Var2 = new jp6(this.c, 2, 2, false, null);
            jp6Var2.setCustomRightImage(R.drawable.msg_invited);
            jp6Var2.setNameColor(nwb.x0(null, nwb.ch, false));
            int x0 = nwb.x0(null, nwb.ah, false);
            int x02 = nwb.x0(null, nwb.eh, false);
            jp6Var2.P = true;
            jp6Var2.I = x0;
            jp6Var2.J = x02;
            jp6Var2.setDividerColor(nwb.ih);
            jp6Var = jp6Var2;
        }
        return new re9(jp6Var);
    }
}
