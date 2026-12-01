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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cq2 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cq2(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, vwa vwaVar) {
        this.a = (byte) 4;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = str;
        this.e = vwaVar;
    }

    @Override // shc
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
                boolean T = ae2.T(chat);
                int i2 = this.b;
                if (T) {
                    long j2 = chat.id;
                    fg7.s1(i2).Z2(-j2, j, false, booleanValue, new vy(eVar, j2, b2));
                    break;
                } else {
                    hd hdVar = new hd(3, null, eVar.getContext());
                    hdVar.q(250L);
                    fg7.s1(i2).R(eVar.getParentActivity(), chat.id, eVar, new dq2(hdVar, eVar, i2, j, booleanValue), null);
                    break;
                }
            case 1:
                uz3 uz3Var = (uz3) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e eVar2 = uz3Var.i1;
                iArr[0] = iArr[0] + 1;
                if (((Boolean) obj).booleanValue()) {
                    iArr[1] = iArr[1] + 1;
                }
                if (iArr[0] == i && iArr[1] > 0) {
                    uz3Var.dismiss();
                    h31.g(eVar2, new m8b(eVar2.getFragmentView().getContext(), (TLObject) arrayList.get(0), iArr[1], 2, null, eVar2.getResourceProvider()), 1500).j();
                    break;
                }
                break;
            case 2:
                e eVar3 = (e) obj4;
                y36 y36Var = (y36) obj2;
                ((twa) obj3).a(Boolean.FALSE);
                if (((Boolean) obj).booleanValue()) {
                    if (LaunchActivity.S() != eVar3 || bgc.t0 != i) {
                        h31 Q = p31.Y().Q(R.raw.contact_check, 36, ve6.M0(2131749273, null));
                        Q.j = 5000;
                        Q.j();
                        break;
                    } else {
                        y36Var.run();
                        break;
                    }
                } else {
                    h31 Q2 = p31.Y().Q(R.raw.error, 36, ve6.M0(2131749272, null));
                    Q2.j = 5000;
                    Q2.j();
                    break;
                }
                break;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                uj5 uj5Var = (uj5) obj3;
                Long l = (Long) obj2;
                TL_stories.TL_storyAlbum tL_storyAlbum = (TL_stories.TL_storyAlbum) obj;
                String str = LaunchActivity.C1;
                try {
                    uj5Var.run();
                } catch (Exception e) {
                    ae4.g(e, true);
                }
                LaunchActivity.Q();
                if (tL_storyAlbum == null) {
                    p31 Y = p31.Y();
                    if (Y != null) {
                        et2.u(null, 2131744379, Y, R.raw.story_bomb2, 36);
                        break;
                    }
                } else {
                    Bundle bundle = new Bundle();
                    if (l.longValue() > 0) {
                        bundle.putLong("user_id", l.longValue());
                        bundle.putBoolean("my_profile", l.longValue() == bgc.h(launchActivity.P).e());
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
                vwa vwaVar = (vwa) obj2;
                if (((Boolean) obj).booleanValue()) {
                    i2b.v(i, false).O(tL_starGiftUnique.slug);
                    vwaVar.run();
                    px7.v(tL_starGiftUnique, ve6.a0(null, null, 2131749376, str2));
                    break;
                } else {
                    px7.o(i, tL_starGiftUnique.slug, false);
                    px7.v(tL_starGiftUnique, ve6.a0(null, null, 2131749573, str2));
                    break;
                }
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                dac dacVar = (dac) obj3;
                a87 a87Var = (a87) obj2;
                String str3 = (String) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (i == photoViewer.P4) {
                    photoViewer.n5 = str3;
                    if (!dacVar.r() || !dacVar.a(a87Var, photoViewer.n5)) {
                        photoViewer.p0.u(19);
                        photoViewer.p0.u(20);
                        break;
                    } else {
                        boolean z = photoViewer.m5;
                        r7 r7Var = photoViewer.p0;
                        if (z) {
                            r7Var.S(20);
                            photoViewer.p0.u(19);
                            break;
                        } else {
                            r7Var.S(19);
                            photoViewer.p0.u(20);
                            break;
                        }
                    }
                }
                break;
            case 6:
                dr9 dr9Var = (dr9) obj4;
                xk0 xk0Var = (xk0) obj3;
                String str4 = (String) obj2;
                SpannableString spannableString = (SpannableString) obj;
                if (i == dr9Var.J && dr9Var.y == xk0Var) {
                    Editable text = dr9Var.f.getText();
                    if (TextUtils.equals(str4, text)) {
                        for (il2 il2Var : (il2[]) text.getSpans(0, text.length(), il2.class)) {
                            text.removeSpan(il2Var);
                        }
                        il2[] il2VarArr = (il2[]) spannableString.getSpans(0, spannableString.length(), il2.class);
                        int length = text.length();
                        for (int i3 = 0; i3 < il2VarArr.length; i3++) {
                            int spanStart = spannableString.getSpanStart(il2VarArr[i3]);
                            int spanEnd = spannableString.getSpanEnd(il2VarArr[i3]);
                            if (spanStart >= 0 && spanEnd <= length && spanStart < spanEnd) {
                                text.setSpan(il2VarArr[i3], spanStart, spanEnd, 33);
                            }
                        }
                        dr9Var.I = str4;
                        break;
                    }
                }
                break;
            case 7:
                k51 k51Var = (k51) obj4;
                Context context = (Context) obj3;
                ysb ysbVar = (ysb) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                if (savedStarGift != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k51Var.getText());
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) l51.b(ve6.M0(2131744868, null), new qka(this.b, (Object) context, (Object) ysbVar, (Object) savedStarGift, (byte) 3), ysbVar, null));
                    k51Var.setText(spannableStringBuilder);
                    break;
                }
                break;
            default:
                DictationAsr.e0((String) obj4, ((String[]) obj3)[((Integer) obj).intValue()]);
                ((shc) obj2).a(Integer.valueOf(i));
                break;
        }
    }

    public /* synthetic */ cq2(uz3 uz3Var, int[] iArr, int i, ArrayList arrayList) {
        this.a = (byte) 1;
        this.c = uz3Var;
        this.d = iArr;
        this.b = i;
        this.e = arrayList;
    }

    public /* synthetic */ cq2(twa twaVar, e eVar, int i, y36 y36Var) {
        this.a = (byte) 2;
        this.d = twaVar;
        this.c = eVar;
        this.b = i;
        this.e = y36Var;
    }

    public /* synthetic */ cq2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ cq2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
