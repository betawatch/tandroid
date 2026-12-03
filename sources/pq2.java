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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pq2 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pq2(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, pxa pxaVar) {
        this.a = (byte) 4;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = str;
        this.e = pxaVar;
    }

    @Override // qic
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
                    zg7.s1(i2).Y2(-j2, j, false, booleanValue, new iz(eVar, j2, b2));
                    break;
                } else {
                    pd pdVar = new pd(3, null, eVar.getContext());
                    pdVar.q(250L);
                    zg7.s1(i2).R(eVar.getParentActivity(), chat.id, eVar, new qq2(pdVar, eVar, i2, j, booleanValue), null);
                    break;
                }
            case 1:
                o04 o04Var = (o04) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e eVar2 = o04Var.i1;
                iArr[0] = iArr[0] + 1;
                if (((Boolean) obj).booleanValue()) {
                    iArr[1] = iArr[1] + 1;
                }
                if (iArr[0] == i && iArr[1] > 0) {
                    o04Var.dismiss();
                    t31.g(eVar2, new g9b(eVar2.getFragmentView().getContext(), (TLObject) arrayList.get(0), iArr[1], 2, null, eVar2.getResourceProvider()), 1500).j();
                    break;
                }
                break;
            case 2:
                e eVar3 = (e) obj4;
                s46 s46Var = (s46) obj2;
                ((nxa) obj3).a(Boolean.FALSE);
                if (((Boolean) obj).booleanValue()) {
                    if (LaunchActivity.S() != eVar3 || ygc.t0 != i) {
                        t31 Q = b41.Y().Q(R.raw.contact_check, 36, pf6.M0(2131749273, null));
                        Q.j = 5000;
                        Q.j();
                        break;
                    } else {
                        s46Var.run();
                        break;
                    }
                } else {
                    t31 Q2 = b41.Y().Q(R.raw.error, 36, pf6.M0(2131749272, null));
                    Q2.j = 5000;
                    Q2.j();
                    break;
                }
                break;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                ok5 ok5Var = (ok5) obj3;
                Long l = (Long) obj2;
                TL_stories.TL_storyAlbum tL_storyAlbum = (TL_stories.TL_storyAlbum) obj;
                String str = LaunchActivity.C1;
                try {
                    ok5Var.run();
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                LaunchActivity.Q();
                if (tL_storyAlbum == null) {
                    b41 Y = b41.Y();
                    if (Y != null) {
                        wt2.v(null, 2131744373, Y, R.raw.story_bomb2, 36);
                        break;
                    }
                } else {
                    Bundle bundle = new Bundle();
                    if (l.longValue() > 0) {
                        bundle.putLong("user_id", l.longValue());
                        bundle.putBoolean("my_profile", l.longValue() == ygc.h(launchActivity.P).e());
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
                pxa pxaVar = (pxa) obj2;
                if (((Boolean) obj).booleanValue()) {
                    c3b.v(i, false).O(tL_starGiftUnique.slug);
                    pxaVar.run();
                    gy7.v(tL_starGiftUnique, pf6.a0(null, null, 2131749376, str2));
                    break;
                } else {
                    gy7.o(i, tL_starGiftUnique.slug, false);
                    gy7.v(tL_starGiftUnique, pf6.a0(null, null, 2131749573, str2));
                    break;
                }
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                zac zacVar = (zac) obj3;
                t87 t87Var = (t87) obj2;
                String str3 = (String) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (i == photoViewer.P4) {
                    photoViewer.n5 = str3;
                    if (!zacVar.r() || !zacVar.a(t87Var, photoViewer.n5)) {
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
                ur9 ur9Var = (ur9) obj4;
                jl0 jl0Var = (jl0) obj3;
                String str4 = (String) obj2;
                SpannableString spannableString = (SpannableString) obj;
                if (i == ur9Var.J && ur9Var.y == jl0Var) {
                    Editable text = ur9Var.f.getText();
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
                        ur9Var.I = str4;
                        break;
                    }
                }
                break;
            case 7:
                w51 w51Var = (w51) obj4;
                Context context = (Context) obj3;
                stb stbVar = (stb) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                if (savedStarGift != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(w51Var.getText());
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) x51.b(pf6.M0(2131744862, null), new tka(this.b, (Object) context, (Object) stbVar, (Object) savedStarGift, (byte) 4), stbVar, null));
                    w51Var.setText(spannableStringBuilder);
                    break;
                }
                break;
            default:
                DictationAsr.k0((String) obj4, ((String[]) obj3)[((Integer) obj).intValue()]);
                ((qic) obj2).a(Integer.valueOf(i));
                break;
        }
    }

    public /* synthetic */ pq2(o04 o04Var, int[] iArr, int i, ArrayList arrayList) {
        this.a = (byte) 1;
        this.c = o04Var;
        this.d = iArr;
        this.b = i;
        this.e = arrayList;
    }

    public /* synthetic */ pq2(nxa nxaVar, e eVar, int i, s46 s46Var) {
        this.a = (byte) 2;
        this.d = nxaVar;
        this.c = eVar;
        this.b = i;
        this.e = s46Var;
    }

    public /* synthetic */ pq2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ pq2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
