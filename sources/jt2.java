// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jt2 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jt2(ege egeVar, e eVar, int i, k88 k88Var) {
        this.a = (byte) 2;
        this.d = egeVar;
        this.c = eVar;
        this.b = i;
        this.e = k88Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        int i = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                e eVar = (e) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                long j = ((TLRPC.Chat) obj2).id;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                boolean T = xg2.T(chat);
                int i2 = this.b;
                if (T) {
                    long j2 = chat.id;
                    wp7.w1(i2).d3(-j2, j, false, booleanValue, new y00(eVar, j2, b2));
                    break;
                } else {
                    df dfVar = new df(3, null, eVar.getContext());
                    dfVar.r(250L);
                    wp7.w1(i2).R(eVar.getParentActivity(), chat.id, eVar, new kt2(dfVar, eVar, i2, j, booleanValue), null);
                    break;
                }
            case 1:
                h54 h54Var = (h54) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e eVar2 = h54Var.l1;
                iArr[0] = iArr[0] + 1;
                if (((Boolean) obj).booleanValue()) {
                    iArr[1] = iArr[1] + 1;
                }
                if (iArr[0] == i && iArr[1] > 0) {
                    h54Var.dismiss();
                    p51.g(eVar2, new wlb(eVar2.getFragmentView().getContext(), (TLObject) arrayList.get(0), iArr[1], 2, null, eVar2.getResourceProvider()), 1500).j();
                    break;
                }
                break;
            case 2:
                e eVar3 = (e) obj4;
                k88 k88Var = (k88) obj2;
                ((ege) obj3).a(Boolean.FALSE);
                if (((Boolean) obj).booleanValue()) {
                    if (LaunchActivity.T() != eVar3 || aee.w0 != i) {
                        p51 Q = w51.Y().Q(R.raw.contact_check, 36, oo6.M0(2131749169, null));
                        Q.j = 5000;
                        Q.j();
                        break;
                    } else {
                        k88Var.run();
                        break;
                    }
                } else {
                    p51 Q2 = w51.Y().Q(R.raw.error, 36, oo6.M0(2131749168, null));
                    Q2.j = 5000;
                    Q2.j();
                    break;
                }
                break;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                fc6 fc6Var = (fc6) obj3;
                Long l = (Long) obj2;
                TL_stories.TL_storyAlbum tL_storyAlbum = (TL_stories.TL_storyAlbum) obj;
                String str = LaunchActivity.I1;
                try {
                    fc6Var.run();
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                LaunchActivity.R();
                if (tL_storyAlbum == null) {
                    w51 Y = w51.Y();
                    if (Y != null) {
                        rw2.v(null, 2131744183, Y, R.raw.story_bomb2, 36);
                        break;
                    }
                } else {
                    Bundle bundle = new Bundle();
                    if (l.longValue() > 0) {
                        bundle.putLong("user_id", l.longValue());
                        bundle.putBoolean("my_profile", l.longValue() == aee.h(launchActivity.S).e());
                    } else {
                        bundle.putLong("chat_id", -l.longValue());
                    }
                    bundle.putInt("open_story_album_id", i);
                    launchActivity.u0(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 4:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str2 = (String) obj3;
                cab cabVar = (cab) obj2;
                if (((Boolean) obj).booleanValue()) {
                    tfb.v(i, false).O(tL_starGiftUnique.slug);
                    cabVar.run();
                    w88.x(tL_starGiftUnique, oo6.a0(null, null, 2131749284, str2), null);
                    break;
                } else {
                    w88.q(i, tL_starGiftUnique.slug, false);
                    w88.x(tL_starGiftUnique, oo6.a0(null, null, 2131749484, str2), null);
                    break;
                }
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                z7e z7eVar = (z7e) obj3;
                hh7 hh7Var = (hh7) obj2;
                String str3 = (String) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (i == photoViewer.S4) {
                    photoViewer.q5 = str3;
                    if (!z7eVar.t() || !z7eVar.b(hh7Var, photoViewer.q5)) {
                        photoViewer.s0.u(19);
                        photoViewer.s0.u(20);
                        break;
                    } else {
                        boolean z = photoViewer.p5;
                        t7 t7Var = photoViewer.s0;
                        if (z) {
                            t7Var.S(20);
                            photoViewer.s0.u(19);
                            break;
                        } else {
                            t7Var.S(19);
                            photoViewer.s0.u(20);
                            break;
                        }
                    }
                }
                break;
            case 6:
                q2a q2aVar = (q2a) obj4;
                jn0 jn0Var = (jn0) obj3;
                String str4 = (String) obj2;
                SpannableString spannableString = (SpannableString) obj;
                if (i == q2aVar.M && q2aVar.y == jn0Var) {
                    Editable text = q2aVar.f.getText();
                    if (TextUtils.equals(str4, text)) {
                        for (mo2 mo2Var : (mo2[]) text.getSpans(0, text.length(), mo2.class)) {
                            text.removeSpan(mo2Var);
                        }
                        mo2[] mo2VarArr = (mo2[]) spannableString.getSpans(0, spannableString.length(), mo2.class);
                        int length = text.length();
                        for (int i3 = 0; i3 < mo2VarArr.length; i3++) {
                            int spanStart = spannableString.getSpanStart(mo2VarArr[i3]);
                            int spanEnd = spannableString.getSpanEnd(mo2VarArr[i3]);
                            if (spanStart >= 0 && spanEnd <= length && spanStart < spanEnd) {
                                text.setSpan(mo2VarArr[i3], spanStart, spanEnd, 33);
                            }
                        }
                        q2aVar.L = str4;
                        break;
                    }
                }
                break;
            case 7:
                hdb hdbVar = (hdb) obj4;
                xm7 xm7Var = (xm7) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) obj2;
                if (((Boolean) obj).booleanValue()) {
                    an.i3(new ts1((Object) tL_starGiftUnique2.slug, this.b, (Object) new qt9(hdbVar, xm7Var, (byte) 17), 0, (byte) 12), hdb.E3[0]);
                    break;
                } else {
                    hdbVar.u2();
                    xm7Var.a(Boolean.FALSE);
                    break;
                }
            case 8:
                hdb hdbVar2 = (hdb) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                xm7 xm7Var2 = (xm7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    hdbVar2.g2(arrayList2, i + 1, xm7Var2);
                    break;
                }
                break;
            case 9:
                u71 u71Var = (u71) obj4;
                Context context = (Context) obj3;
                bqd bqdVar = (bqd) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                if (savedStarGift != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(u71Var.getText());
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) v71.b(oo6.M0(2131744672, null), new iwa(this.b, (Object) context, (Object) bqdVar, (Object) savedStarGift, (byte) 6), bqdVar, null));
                    u71Var.setText(spannableStringBuilder);
                    break;
                }
                break;
            case 10:
                v78 v78Var = (v78) obj3;
                oe5 oe5Var = (oe5) obj2;
                ege egeVar = (ege) obj;
                if (ife.c(i, (String) obj4)) {
                    v78Var.dismiss();
                    egeVar.a(null);
                    break;
                } else {
                    egeVar.a(oe5Var);
                    break;
                }
            case 11:
                String str5 = (String) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                v78 v78Var2 = (v78) obj2;
                String str6 = (String) obj;
                if ("WALLET_SEND_UNCERTAIN".equals(str6)) {
                    ife.h(i, str5, user.id);
                    gfe.j(gfe.k(), str6);
                    break;
                } else {
                    ife.a(i, str5);
                    gfe.j(v78Var2.j(), str6);
                    break;
                }
            default:
                DictationAsr.F0((String) obj4, ((String[]) obj3)[((Integer) obj).intValue()]);
                ((ege) obj2).a(Integer.valueOf(i));
                break;
        }
    }

    public /* synthetic */ jt2(d01 d01Var, Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = d01Var;
        this.d = obj;
        this.b = i;
        this.e = obj2;
    }

    public /* synthetic */ jt2(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ jt2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ jt2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
