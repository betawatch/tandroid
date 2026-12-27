// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class em8 {
    public TL_stories.StoryItem a = null;
    public mob b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public mpb i;
    public mpb j;
    public final /* synthetic */ fm8 k;

    public em8(fm8 fm8Var) {
        this.k = fm8Var;
    }

    public final boolean a() {
        mob mobVar = this.b;
        if (mobVar != null) {
            return mobVar.c.H0;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem == null) {
            return true;
        }
        if (storyItem.noforwards) {
            return false;
        }
        if (!storyItem.pinned) {
            return true;
        }
        TLRPC.Chat O0 = wp7.w1(this.k.g2).O0(Long.valueOf(-storyItem.dialogId));
        return O0 == null || !O0.noforwards;
    }

    public final String b() {
        fm8 fm8Var = this.k;
        em8 em8Var = fm8Var.s1;
        if (em8Var.a == null) {
            return null;
        }
        long j = fm8Var.f1;
        int i = fm8Var.g2;
        if (j > 0) {
            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(fm8Var.f1));
            if (nee.p(b2) != null) {
                return em8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", nee.p(b2)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", nee.p(b2), Integer.valueOf(em8Var.a.id));
            }
            return null;
        }
        TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-fm8Var.f1));
        if (xg2.K(O0, false) == null) {
            return null;
        }
        return em8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", xg2.K(O0, false)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", xg2.K(O0, false), Integer.valueOf(em8Var.a.id));
    }

    public final String c() {
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            return storyItem.attachPath;
        }
        return null;
    }

    public final String d() {
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem == null || (messageMedia = storyItem.media) == null) {
            if (this.b == null) {
                return "unknown";
            }
            return "uploading from " + this.b.e;
        }
        if (messageMedia.photo != null) {
            StringBuilder sb = new StringBuilder("photo#");
            sb.append(this.a.media.photo.id);
            sb.append("at");
            return uwb.j(sb, this.a.media.photo.dc_id, "dc");
        }
        if (messageMedia.document == null) {
            return "unknown";
        }
        StringBuilder sb2 = new StringBuilder("doc#");
        sb2.append(this.a.media.document.id);
        sb2.append("at");
        return uwb.j(sb2, this.a.media.document.dc_id, "dc");
    }

    public final mpb e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        mpb mpbVar = this.i;
        if (mpbVar != null || (storyItem = this.a) == null) {
            return mpbVar;
        }
        TLRPC.Document document = storyItem.music;
        mpb mpbVar2 = null;
        if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) an.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
            String str = tL_documentAttributeAudio.title;
            String str2 = tL_documentAttributeAudio.performer;
            if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                mpbVar2 = new mpb();
                mpbVar2.f = true;
                mpbVar2.g = document;
                if (TextUtils.isEmpty(str)) {
                    mpbVar2.k = new SpannableStringBuilder(mpb.d()).append((CharSequence) " ").append((CharSequence) str2);
                } else if (TextUtils.isEmpty(str2)) {
                    mpbVar2.k = new SpannableStringBuilder(mpb.d()).append((CharSequence) " ").append((CharSequence) str);
                } else {
                    SpannableStringBuilder append = new SpannableStringBuilder(mpb.d()).append((CharSequence) " ").append((CharSequence) str2);
                    mpbVar2.k = append;
                    int length = append.length();
                    mpbVar2.k.append((CharSequence) " ・ ");
                    mpbVar2.k.setSpan(new lpb(), length, mpbVar2.k.length(), 33);
                    mpbVar2.k.append((CharSequence) str);
                }
            }
        }
        this.i = mpbVar2;
        return mpbVar2;
    }

    public final File f() {
        TLRPC.Photo photo;
        if (c() != null) {
            return new File(c());
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            TLRPC.MessageMedia messageMedia = storyItem.media;
            int i = 0;
            fm8 fm8Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                gk4.I(fm8Var.g2);
                File L = gk4.L(nob.B(fm8Var.g2, this.a));
                if (L.exists()) {
                    return L;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File L2 = gk4.L(document);
                    if (L2.exists()) {
                        return L2;
                    }
                }
                ArrayList<TLRPC.Document> arrayList = this.a.media.alt_documents;
                int size = arrayList.size();
                while (i < size) {
                    TLRPC.Document document2 = arrayList.get(i);
                    i++;
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        File L3 = gk4.L(document3);
                        if (L3.exists()) {
                            return L3;
                        }
                    }
                }
                return gk4.L(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize y = gk4.y(photo.sizes, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false);
                gk4.I(fm8Var.g2);
                File M = gk4.M(y, null, true, true);
                if (M.exists()) {
                    return M;
                }
                gk4.I(fm8Var.g2);
                return gk4.M(y, null, false, true);
            }
        }
        return null;
    }

    public final mpb g() {
        ArrayList arrayList;
        TLRPC.Chat O0;
        TLRPC.Chat O02;
        mpb mpbVar = this.j;
        if (mpbVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            mpb mpbVar2 = null;
            if (storyItem != null) {
                int i = this.k.g2;
                if (storyItem.fwd_from != null) {
                    mpbVar2 = new mpb();
                    mpbVar2.a = i;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = cm3.n(peer);
                        mpbVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            mpbVar2.k = new SpannableStringBuilder(hh7.v6()).append((CharSequence) " ").append((CharSequence) nee.r(wp7.w1(i).b2(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat O03 = wp7.w1(i).O0(Long.valueOf(-n));
                            mpbVar2.k = new SpannableStringBuilder(xg2.V(O03) ? hh7.G() : hh7.u2()).append((CharSequence) " ").append((CharSequence) (O03 != null ? O03.title : ""));
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        mpbVar2.k = new SpannableStringBuilder(hh7.v6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    mpbVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        mpbVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    mpbVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (r2 < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(r2) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(r2);
                        }
                        r2++;
                    }
                    if (tL_mediaAreaChannelPost != null && (O02 = wp7.w1(i).O0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        mpbVar2 = new mpb();
                        mpbVar2.b = Long.valueOf(-O02.id);
                        mpbVar2.e = true;
                        mpbVar2.a = i;
                        mpbVar2.f = true;
                        mpbVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        mpbVar2.k = new SpannableStringBuilder(xg2.V(O02) ? hh7.G() : hh7.u2()).append((CharSequence) " ").append((CharSequence) O02.title);
                    }
                }
                this.j = mpbVar2;
                return mpbVar2;
            }
            mob mobVar = this.b;
            if (mobVar != null) {
                vqb vqbVar = mobVar.c;
                if (vqbVar != null) {
                    if (vqbVar.n) {
                        mpbVar2 = new mpb();
                        mpbVar2.k = vqbVar.p;
                        String str = vqbVar.s;
                        mpbVar2.l = str;
                        mpbVar2.f = TextUtils.isEmpty(str);
                    } else if (vqbVar.u && (arrayList = vqbVar.v) != null && arrayList.size() > 0) {
                        hh7 hh7Var = (hh7) vqbVar.v.get(0);
                        long p = vqb.p(hh7Var);
                        if (p < 0 && (O0 = wp7.w1(hh7Var.K1).O0(Long.valueOf(-p))) != null) {
                            mpbVar2 = new mpb();
                            mpbVar2.b = Long.valueOf(p);
                            mpbVar2.e = true;
                            mpbVar2.a = hh7Var.K1;
                            mpbVar2.f = true;
                            Boolean C = vqb.C(hh7Var);
                            mpbVar2.d = Integer.valueOf(C != null ? C.booleanValue() ? hh7Var.k.fwd_from.channel_post : hh7Var.i1() : 0);
                            mpbVar2.k = new SpannableStringBuilder(xg2.V(O0) ? hh7.G() : hh7.u2()).append((CharSequence) " ").append((CharSequence) O0.title);
                        }
                    }
                }
                this.j = mpbVar2;
                return mpbVar2;
            }
        }
        return mpbVar;
    }

    public final boolean h() {
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        if (!this.e) {
            return false;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem == null || (messageMedia = storyItem.media) == null || (document = messageMedia.getDocument()) == null) {
            if (this.b != null) {
                return !r5.c.Y;
            }
            return true;
        }
        for (int i = 0; i < document.attributes.size(); i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if ((documentAttribute instanceof TLRPC.TL_documentAttributeVideo) && documentAttribute.nosound) {
                return false;
            }
        }
        return true;
    }

    public final boolean i(long j) {
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem == null) {
            return false;
        }
        TLRPC.MessageMedia messageMedia = storyItem.media;
        return (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) && j == ((TLRPC.TL_messageMediaVideoStream) messageMedia).call.id;
    }

    public final boolean j() {
        String str;
        TLRPC.MessageMedia messageMedia;
        mob mobVar = this.b;
        if (mobVar != null) {
            return mobVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            return hh7.W4(document) || "video/mp4".equals(document.mime_type);
        }
        TL_stories.StoryItem storyItem2 = this.a;
        if (storyItem2 == null || storyItem2.media != null || (str = storyItem2.attachPath) == null) {
            return false;
        }
        return str.toLowerCase().endsWith(".mp4");
    }

    public final void k(TL_stories.StoryItem storyItem) {
        TLRPC.MessageMedia messageMedia;
        this.a = storyItem;
        this.j = null;
        this.i = null;
        this.b = null;
        this.d = storyItem instanceof TL_stories.TL_storyItemSkipped;
        this.e = j();
        TL_stories.StoryItem storyItem2 = this.a;
        this.f = (storyItem2 == null || (messageMedia = storyItem2.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
    }

    public final void l() {
        int i;
        this.g = false;
        fm8 fm8Var = this.k;
        ql8 ql8Var = fm8Var.o0;
        em8 em8Var = fm8Var.s1;
        mob mobVar = em8Var.b;
        if (mobVar != null) {
            CharSequence charSequence = mobVar.c.C0;
            this.h = charSequence;
            CharSequence m = o24.m(charSequence, ql8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            SpannableStringBuilder spannableStringBuilder = m == null ? new SpannableStringBuilder() : SpannableStringBuilder.valueOf(m);
            TLRPC.User b2 = wp7.w1(fm8Var.g2).b2(Long.valueOf(fm8Var.f1));
            if (fm8Var.f1 < 0 || wp7.w1(fm8Var.g2).t5(b2)) {
                hh7.d(spannableStringBuilder, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = em8Var.a;
        if (storyItem != null) {
            if (!storyItem.translated || storyItem.translatedText == null || !TextUtils.equals(storyItem.translatedLng, o6e.D0())) {
                String str = em8Var.a.caption;
                this.h = str;
                CharSequence m2 = o24.m(str, ql8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 == null || em8Var.a.entities == null) {
                    return;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(hh7.O5(new SpannableStringBuilder(em8Var.a.caption), em8Var.a.entities, ql8Var.e0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(o24.m(valueOf, ql8Var.e0.getPaint().getFontMetricsInt(), false, null, 0));
                i = (fm8Var.f1 < 0 || wp7.w1(fm8Var.g2).t5(wp7.w1(fm8Var.g2).b2(Long.valueOf(fm8Var.f1)))) ? 1 : 0;
                if (i != 0) {
                    hh7.d(valueOf, true);
                }
                hh7.b(valueOf, em8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf;
                return;
            }
            this.g = true;
            TLRPC.TL_textWithEntities tL_textWithEntities = em8Var.a.translatedText;
            String str2 = tL_textWithEntities.text;
            this.h = str2;
            CharSequence m3 = o24.m(str2, ql8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 == null || tL_textWithEntities.entities == null) {
                return;
            }
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(hh7.O5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, ql8Var.e0.getPaint().getFontMetricsInt(), false));
            SpannableStringBuilder.valueOf(o24.m(valueOf2, ql8Var.e0.getPaint().getFontMetricsInt(), false, null, 0));
            i = (fm8Var.f1 < 0 || wp7.w1(fm8Var.g2).t5(wp7.w1(fm8Var.g2).b2(Long.valueOf(fm8Var.f1)))) ? 1 : 0;
            if (i != 0) {
                hh7.d(valueOf2, true);
            }
            hh7.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
            this.h = valueOf2;
        }
    }
}
