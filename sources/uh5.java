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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class uh5 extends sd9 {
    public final Context c;
    public final j2a d;
    public sh5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ vh5 x;

    public uh5(vh5 vh5Var, Context context) {
        this.x = vh5Var;
        this.c = context;
        j2a j2aVar = new j2a(true);
        this.d = j2aVar;
        j2aVar.a = new th5(this);
    }

    @Override // yd9
    public final void A(ue9 ue9Var) {
        View view = ue9Var.a;
        if (view instanceof wn6) {
            ((wn6) view).a();
        }
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        View view = ue9Var.a;
        return !((view instanceof wn6) && this.x.V1.contains(Long.valueOf(((wn6) view).getUserId()))) && ue9Var.f == 0;
    }

    @Override // yd9
    public final int b() {
        return this.f;
    }

    @Override // yd9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // yd9
    public final void f() {
        this.f = 1;
        j2a j2aVar = this.d;
        int size = j2aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = j2aVar.e.size();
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
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        TLObject tLObject;
        boolean z;
        TLRPC.User X1;
        int size;
        String str;
        boolean z2;
        int size2;
        j2a j2aVar = this.d;
        ArrayList arrayList = j2aVar.e;
        ArrayList arrayList2 = j2aVar.g;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                q95 q95Var = (q95) view;
                if (i == this.s) {
                    q95Var.setText(ag6.M0(2131752341, null));
                    return;
                } else {
                    if (i == this.w) {
                        q95Var.setText(ag6.M0(2131749298, null));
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
                vh5 vh5Var = this.x;
                if (z) {
                    X1 = (TLRPC.User) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    X1 = kh7.s1(vh5Var.a).X1(Long.valueOf(e97.C1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    X1 = kh7.s1(vh5Var.a).X1(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = bjc.p(X1);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = j2aVar.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = j2aVar.c;
                            if (str2.startsWith("@")) {
                                str2 = str2.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "@");
                                spannableStringBuilder2.append((CharSequence) p);
                                int A1 = pl.A1(p, str2);
                                if (A1 != -1) {
                                    int length = str2.length();
                                    if (A1 == 0) {
                                        length++;
                                    } else {
                                        A1++;
                                    }
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(lvb.w0(null, lvb.gh, false)), A1, length + A1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                ef4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = bjc.r(X1);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int A12 = pl.A1(r, str);
                            if (A12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(lvb.w0(null, lvb.gh, false)), A12, str.length() + A12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        wn6 wn6Var = (wn6) view;
                        wn6Var.setTag(Integer.valueOf(i));
                        wn6Var.setCustomImageVisible(vh5Var.V1.contains(Long.valueOf(X1.id)));
                        wn6Var.c(X1, spannableStringBuilder, p, false);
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
                wn6 wn6Var2 = (wn6) view;
                wn6Var2.setTag(Integer.valueOf(i));
                wn6Var2.setCustomImageVisible(vh5Var.V1.contains(Long.valueOf(X1.id)));
                wn6Var2.c(X1, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof TLRPC.User;
                vh5 vh5Var2 = this.x;
                if (z) {
                }
                String p2 = bjc.p(X1);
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
                wn6 wn6Var22 = (wn6) view;
                wn6Var22.setTag(Integer.valueOf(i));
                wn6Var22.setCustomImageVisible(vh5Var2.V1.contains(Long.valueOf(X1.id)));
                wn6Var22.c(X1, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof TLRPC.User;
        vh5 vh5Var22 = this.x;
        if (z) {
        }
        String p22 = bjc.p(X1);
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
        wn6 wn6Var222 = (wn6) view;
        wn6Var222.setTag(Integer.valueOf(i));
        wn6Var222.setCustomImageVisible(vh5Var22.V1.contains(Long.valueOf(X1.id)));
        wn6Var222.c(X1, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, q95] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        wn6 wn6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? q95Var = new q95(context, null);
                jwb.h(lvb.ah, null, q95Var);
                q95Var.setTextColor(lvb.Hh);
                wn6Var = q95Var;
            } else if (i != 2) {
                wn6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new ge9(-1, pl.M(56.0f)));
                wn6Var = view;
            }
        } else {
            wn6 wn6Var2 = new wn6(this.c, 2, 2, false, null);
            wn6Var2.setCustomRightImage(R.drawable.msg_invited);
            wn6Var2.setNameColor(lvb.w0(null, lvb.eh, false));
            int w0 = lvb.w0(null, lvb.ch, false);
            int w02 = lvb.w0(null, lvb.gh, false);
            wn6Var2.P = true;
            wn6Var2.I = w0;
            wn6Var2.J = w02;
            wn6Var2.setDividerColor(lvb.kh);
            wn6Var = wn6Var2;
        }
        return new dd9(wn6Var);
    }
}
