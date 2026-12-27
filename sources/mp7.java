// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mp7 {
    public boolean b;
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int a = 0;
    public final int[] g = new int[6];
    public final int[] h = new int[6];

    public static mp7 a(TLRPC.EmojiStatus emojiStatus) {
        if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible)) {
            return null;
        }
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
        mp7 mp7Var = new mp7();
        mp7Var.c = -1;
        mp7Var.d = true;
        int i = tL_emojiStatusCollectible.edge_color | (-16777216);
        int[] iArr = mp7Var.g;
        iArr[0] = i;
        int i2 = tL_emojiStatusCollectible.center_color | (-16777216);
        iArr[1] = i2;
        iArr[2] = i;
        iArr[3] = i2;
        int i3 = tL_emojiStatusCollectible.text_color | (-16777216);
        iArr[4] = i3;
        iArr[5] = i3;
        System.arraycopy(iArr, 0, mp7Var.h, 0, 6);
        mp7Var.a = tL_emojiStatusCollectible.pattern_color | (-16777216);
        return mp7Var;
    }

    public static mp7 b(TLRPC.TL_help_peerColorOption tL_help_peerColorOption) {
        if (tL_help_peerColorOption == null) {
            return null;
        }
        mp7 mp7Var = new mp7();
        mp7Var.c = tL_help_peerColorOption.color_id;
        mp7Var.d = tL_help_peerColorOption.hidden;
        int i = tL_help_peerColorOption.flags;
        if ((i & 8) != 0) {
            mp7Var.e = tL_help_peerColorOption.channel_min_level;
        }
        if ((i & 16) != 0) {
            mp7Var.f = tL_help_peerColorOption.group_min_level;
        }
        System.arraycopy(p(tL_help_peerColorOption.colors), 0, mp7Var.g, 0, 6);
        System.arraycopy(p(tL_help_peerColorOption.dark_colors), 0, mp7Var.h, 0, 6);
        return mp7Var;
    }

    public static int[] p(ajc ajcVar) {
        ArrayList<Integer> arrayList;
        int[] iArr = new int[6];
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        iArr[4] = 0;
        iArr[5] = 0;
        if (ajcVar instanceof cjc) {
            arrayList = ((cjc) ajcVar).colors;
        } else if (ajcVar instanceof bjc) {
            bjc bjcVar = (bjc) ajcVar;
            ArrayList<Integer> arrayList2 = bjcVar.palette_colors;
            ArrayList<Integer> arrayList3 = bjcVar.bg_colors;
            ArrayList<Integer> arrayList4 = bjcVar.story_colors;
            ArrayList<Integer> arrayList5 = new ArrayList<>();
            if (arrayList2 != null) {
                for (int i = 0; i < Math.min(2, arrayList2.size()); i++) {
                    arrayList5.add(arrayList2.get(i));
                }
            }
            if (arrayList3 != null) {
                for (int i2 = 0; i2 < Math.min(2, arrayList3.size()); i2++) {
                    arrayList5.add(arrayList3.get(i2));
                }
            }
            if (arrayList4 != null) {
                for (int i3 = 0; i3 < Math.min(2, arrayList4.size()); i3++) {
                    arrayList5.add(arrayList4.get(i3));
                }
            }
            arrayList = arrayList5;
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            if (arrayList.size() > 0) {
                Arrays.fill(iArr, arrayList.get(0).intValue() | (-16777216));
            }
            for (int i4 = 0; i4 < Math.min(6, arrayList.size()); i4++) {
                iArr[i4] = arrayList.get(i4).intValue() | (-16777216);
            }
        }
        return iArr;
    }

    public final int c(boolean z) {
        return o(z) ? j(z) : h(z);
    }

    public final int d(boolean z) {
        if (o(z)) {
            return (z ? this.h : this.g)[3];
        }
        return h(z);
    }

    public final int e(int i, bqd bqdVar) {
        int i2;
        if (i < 0 || i > 5) {
            return 0;
        }
        if (!this.b || (i2 = this.c) < 0 || i2 >= 7) {
            return (bqdVar != null ? bqdVar.a() : fqd.I.o() ? this.h : this.g)[i];
        }
        return fqd.u0(fqd.l8[i2], bqdVar);
    }

    public final int f() {
        return (fqd.I.o() ? this.h : this.g)[0];
    }

    public final int g() {
        return (fqd.I.o() ? this.h : this.g)[1];
    }

    public final int h(boolean z) {
        return (z ? this.h : this.g)[1];
    }

    public final int i() {
        return (fqd.I.o() ? this.h : this.g)[2];
    }

    public final int j(boolean z) {
        return (z ? this.h : this.g)[2];
    }

    public final int k() {
        return (fqd.I.o() ? this.h : this.g)[4];
    }

    public final int l(boolean z) {
        return z ? this.f : this.e;
    }

    public final int m(boolean z) {
        if (o(z)) {
            return (z ? this.h : this.g)[4];
        }
        return j(z);
    }

    public final int n(boolean z) {
        boolean o = o(z);
        int[] iArr = this.g;
        int[] iArr2 = this.h;
        if (o) {
            if (z) {
                iArr = iArr2;
            }
            return iArr[5];
        }
        if (z) {
            iArr = iArr2;
        }
        return iArr[3];
    }

    public final boolean o(boolean z) {
        int[] iArr = this.g;
        int[] iArr2 = this.h;
        int i = (z ? iArr2 : iArr)[5];
        if (z) {
            iArr = iArr2;
        }
        return i != iArr[0];
    }
}
