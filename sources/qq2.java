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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qq2 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qq2(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, dza dzaVar) {
        this.a = (byte) 4;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = str;
        this.e = dzaVar;
    }

    @Override // fkc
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
                boolean T = ne2.T(chat);
                int i2 = this.b;
                if (T) {
                    long j2 = chat.id;
                    kh7.s1(i2).Z2(-j2, j, false, booleanValue, new jz(eVar, j2, b2));
                    break;
                } else {
                    qd qdVar = new qd(3, null, eVar.getContext());
                    qdVar.q(250L);
                    kh7.s1(i2).R(eVar.getParentActivity(), chat.id, eVar, new rq2(qdVar, eVar, i2, j, booleanValue), null);
                    break;
                }
            case 1:
                p04 p04Var = (p04) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e eVar2 = p04Var.i1;
                iArr[0] = iArr[0] + 1;
                if (((Boolean) obj).booleanValue()) {
                    iArr[1] = iArr[1] + 1;
                }
                if (iArr[0] == i && iArr[1] > 0) {
                    p04Var.dismiss();
                    u31.g(eVar2, new tab(eVar2.getFragmentView().getContext(), (TLObject) arrayList.get(0), iArr[1], 2, null, eVar2.getResourceProvider()), 1500).j();
                    break;
                }
                break;
            case 2:
                e eVar3 = (e) obj4;
                c56 c56Var = (c56) obj2;
                ((bza) obj3).a(Boolean.FALSE);
                if (((Boolean) obj).booleanValue()) {
                    if (LaunchActivity.S() != eVar3 || nic.t0 != i) {
                        u31 Q = c41.Y().Q(R.raw.contact_check, 36, ag6.M0(2131749273, null));
                        Q.j = 5000;
                        Q.j();
                        break;
                    } else {
                        c56Var.run();
                        break;
                    }
                } else {
                    u31 Q2 = c41.Y().Q(R.raw.error, 36, ag6.M0(2131749272, null));
                    Q2.j = 5000;
                    Q2.j();
                    break;
                }
                break;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                oh5 oh5Var = (oh5) obj3;
                Long l = (Long) obj2;
                TL_stories.TL_storyAlbum tL_storyAlbum = (TL_stories.TL_storyAlbum) obj;
                String str = LaunchActivity.C1;
                try {
                    oh5Var.run();
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                LaunchActivity.Q();
                if (tL_storyAlbum == null) {
                    c41 Y = c41.Y();
                    if (Y != null) {
                        zt2.u(null, 2131744328, Y, R.raw.story_bomb2, 36);
                        break;
                    }
                } else {
                    Bundle bundle = new Bundle();
                    if (l.longValue() > 0) {
                        bundle.putLong("user_id", l.longValue());
                        bundle.putBoolean("my_profile", l.longValue() == nic.h(launchActivity.P).e());
                    } else {
                        bundle.putLong("chat_id", -l.longValue());
                    }
                    bundle.putInt("open_story_album_id", i);
                    launchActivity.t0(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 4:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str2 = (String) obj3;
                dza dzaVar = (dza) obj2;
                if (((Boolean) obj).booleanValue()) {
                    o4b.v(i, false).O(tL_starGiftUnique.slug);
                    dzaVar.run();
                    pz7.w(tL_starGiftUnique, ag6.a0(null, null, 2131749376, str2));
                    break;
                } else {
                    pz7.p(i, tL_starGiftUnique.slug, false);
                    pz7.w(tL_starGiftUnique, ag6.a0(null, null, 2131749573, str2));
                    break;
                }
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                ncc nccVar = (ncc) obj3;
                e97 e97Var = (e97) obj2;
                String str3 = (String) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (i == photoViewer.P4) {
                    photoViewer.n5 = str3;
                    if (!nccVar.s() || !nccVar.b(e97Var, photoViewer.n5)) {
                        photoViewer.p0.u(19);
                        photoViewer.p0.u(20);
                        break;
                    } else {
                        boolean z = photoViewer.m5;
                        s7 s7Var = photoViewer.p0;
                        if (z) {
                            s7Var.S(20);
                            photoViewer.p0.u(19);
                            break;
                        } else {
                            s7Var.S(19);
                            photoViewer.p0.u(20);
                            break;
                        }
                    }
                }
                break;
            case 6:
                zs9 zs9Var = (zs9) obj4;
                kl0 kl0Var = (kl0) obj3;
                String str4 = (String) obj2;
                SpannableString spannableString = (SpannableString) obj;
                if (i == zs9Var.J && zs9Var.y == kl0Var) {
                    Editable text = zs9Var.f.getText();
                    if (TextUtils.equals(str4, text)) {
                        for (vl2 vl2Var : (vl2[]) text.getSpans(0, text.length(), vl2.class)) {
                            text.removeSpan(vl2Var);
                        }
                        vl2[] vl2VarArr = (vl2[]) spannableString.getSpans(0, spannableString.length(), vl2.class);
                        int length = text.length();
                        for (int i3 = 0; i3 < vl2VarArr.length; i3++) {
                            int spanStart = spannableString.getSpanStart(vl2VarArr[i3]);
                            int spanEnd = spannableString.getSpanEnd(vl2VarArr[i3]);
                            if (spanStart >= 0 && spanEnd <= length && spanStart < spanEnd) {
                                text.setSpan(vl2VarArr[i3], spanStart, spanEnd, 33);
                            }
                        }
                        zs9Var.I = str4;
                        break;
                    }
                }
                break;
            case 7:
                x51 x51Var = (x51) obj4;
                Context context = (Context) obj3;
                hvb hvbVar = (hvb) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                if (savedStarGift != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(x51Var.getText());
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) y51.b(ag6.M0(2131744817, null), new ama(this.b, (Object) context, (Object) hvbVar, (Object) savedStarGift, (byte) 4), hvbVar, null));
                    x51Var.setText(spannableStringBuilder);
                    break;
                }
                break;
            default:
                DictationAsr.p0((String) obj4, ((String[]) obj3)[((Integer) obj).intValue()]);
                ((fkc) obj2).a(Integer.valueOf(i));
                break;
        }
    }

    public /* synthetic */ qq2(p04 p04Var, int[] iArr, int i, ArrayList arrayList) {
        this.a = (byte) 1;
        this.c = p04Var;
        this.d = iArr;
        this.b = i;
        this.e = arrayList;
    }

    public /* synthetic */ qq2(bza bzaVar, e eVar, int i, c56 c56Var) {
        this.a = (byte) 2;
        this.d = bzaVar;
        this.c = eVar;
        this.b = i;
        this.e = c56Var;
    }

    public /* synthetic */ qq2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ qq2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
