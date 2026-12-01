// default package

import android.util.Pair;
import android.util.SparseArray;
import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.PriorityQueue;
import java.util.UUID;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ft4 implements k94 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final jq4 Q;
    public long A;
    public long B;
    public et4 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public m94 I;
    public c7c[] J;
    public c7c[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final tjb a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final n28 i;
    public final zxb j;
    public final ow4 o;
    public final vk8 p;
    public final sed q;
    public de9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public n28 w;
    public long x;
    public int y;
    public long z;
    public final ni2 k = new ni2((byte) 27);
    public final n28 l = new n28(16);
    public final n28 e = new n28(lld.a);
    public final n28 f = new n28(6);
    public final n28 g = new n28();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        iq4 iq4Var = new iq4();
        iq4Var.s = pj7.n("application/x-emsg");
        Q = new jq4(iq4Var);
    }

    public ft4(tjb tjbVar, int i, zxb zxbVar, List list, vk8 vk8Var) {
        this.a = tjbVar;
        this.b = i;
        this.j = zxbVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = vk8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new n28(bArr);
        mr5 mr5Var = or5.b;
        this.r = de9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = m94.v;
        this.J = new c7c[0];
        this.K = new c7c[0];
        this.o = new ow4(new ov3(this, (byte) 24));
        this.q = new sed((byte) 22);
        this.N = -1L;
        this.O = -1L;
    }

    public static int g(int i) {
        int i2 = (i & 1) != 0 ? 64 : 0;
        return (i & 2) != 0 ? i2 | 128 : i2;
    }

    public static os3 i(ArrayList arrayList) {
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            il7 il7Var = (il7) arrayList.get(i);
            if (il7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = il7Var.e.a;
                m29 b = s2f.b(bArr);
                UUID uuid = b == null ? null : (UUID) b.c;
                if (uuid == null) {
                    bld.f("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new ns3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new os3(null, false, (ns3[]) arrayList2.toArray(new ns3[0]));
    }

    public static void k(n28 n28Var, int i, x6c x6cVar) {
        n28Var.N(i + 8);
        int m = n28Var.m();
        byte[] bArr = lz0.a;
        if ((m & 1) != 0) {
            throw q28.d("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (m & 2) != 0;
        int E = n28Var.E();
        if (E == 0) {
            Arrays.fill(x6cVar.l, 0, x6cVar.e, false);
            return;
        }
        int i2 = x6cVar.e;
        n28 n28Var2 = x6cVar.n;
        if (E != i2) {
            StringBuilder l = nm9.l(E, "Senc sample count ", " is different from fragment sample count");
            l.append(x6cVar.e);
            throw q28.a(l.toString(), null);
        }
        Arrays.fill(x6cVar.l, 0, E, z);
        n28Var2.K(n28Var.a());
        x6cVar.k = true;
        x6cVar.o = true;
        n28Var.k(0, n28Var2.c, n28Var2.a);
        n28Var2.N(0);
        x6cVar.o = false;
    }

    public static Pair l(long j, n28 n28Var) {
        long G;
        long G2;
        n28 n28Var2 = n28Var;
        n28Var2.N(8);
        int e = lz0.e(n28Var2.m());
        n28Var2.O(4);
        long C = n28Var2.C();
        if (e == 0) {
            G = n28Var2.C();
            G2 = n28Var2.C();
        } else {
            G = n28Var2.G();
            G2 = n28Var2.G();
        }
        long j2 = G2 + j;
        String str = mhc.a;
        long b0 = mhc.b0(G, 1000000L, C, RoundingMode.DOWN);
        n28Var2.O(2);
        int H = n28Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = b0;
        int i = 0;
        while (i < H) {
            int m = n28Var2.m();
            if ((Integer.MIN_VALUE & m) != 0) {
                throw q28.a("Unhandled indirect reference", null);
            }
            long C2 = n28Var2.C();
            iArr[i] = m & ConnectionsManager.DEFAULT_DATACENTER_ID;
            jArr[i] = j3;
            jArr3[i] = j4;
            G += C2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            long b02 = mhc.b0(G, 1000000L, C, RoundingMode.DOWN);
            jArr4[i] = b02 - jArr5[i];
            n28Var2.O(4);
            j3 += iArr[i];
            i++;
            H = H;
            n28Var2 = n28Var;
            j4 = b02;
            jArr2 = jArr4;
            jArr3 = jArr5;
        }
        return Pair.create(Long.valueOf(b0), new ui2(iArr, jArr, jArr2, jArr3));
    }

    /* JADX WARN: Code restructure failed: missing block: B:167:0x00ed, code lost:
    
        r2 = r3.a;
        r4 = r3.b;
        r7 = "video/hevc";
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x00f8, code lost:
    
        if (r49.s != 3) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x00fc, code lost:
    
        if (r3.n != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x00fe, code lost:
    
        r6 = r3.d.d[r3.f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x010d, code lost:
    
        r49.D = r6;
        r6 = r3.d.a.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x011b, code lost:
    
        if (j$.util.Objects.equals(r6.t, "video/avc") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x011f, code lost:
    
        if ((r9 & 64) == 0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0131, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0132, code lost:
    
        r49.G = !r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x013a, code lost:
    
        if (r3.f >= r3.i) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x013c, code lost:
    
        ((ic3) r1).l(r49.D, false);
        r1 = r3.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0148, code lost:
    
        if (r1 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x014a, code lost:
    
        r2 = r4.n;
        r1 = r1.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x014e, code lost:
    
        if (r1 == 0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0150, code lost:
    
        r2.O(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0153, code lost:
    
        r1 = r3.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0157, code lost:
    
        if (r4.k == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x015d, code lost:
    
        if (r4.l[r1] == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x015f, code lost:
    
        r2.O(r2.H() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x016c, code lost:
    
        if (r3.c() != false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x016e, code lost:
    
        r49.C = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0171, code lost:
    
        r49.s = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0175, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x017f, code lost:
    
        if (r3.d.a.h != r37) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0181, code lost:
    
        r49.D -= 8;
        ((ic3) r1).l(8, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x018f, code lost:
    
        r6 = "audio/ac4".equals(r3.d.a.g.t);
        r9 = r49.D;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x019f, code lost:
    
        if (r6 == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x01a1, code lost:
    
        r49.E = r3.d(r9, 7);
        bo7.b(r49.D, r13);
        r2.e(7, r13);
        r9 = r49.E + 7;
        r49.E = r9;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x01be, code lost:
    
        r49.D += r9;
        r49.s = 4;
        r49.F = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x01b7, code lost:
    
        r6 = 0;
        r9 = r3.d(r9, 0);
        r49.E = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x012e, code lost:
    
        r6 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0128, code lost:
    
        if (j$.util.Objects.equals(r6.t, "video/hevc") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x012c, code lost:
    
        if ((r9 & 128) == 0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0107, code lost:
    
        r6 = r4.h[r3.f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x01c8, code lost:
    
        r6 = r3.d;
        r9 = r6.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x01ce, code lost:
    
        if (r3.n != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x01d0, code lost:
    
        r10 = r6.f[r3.f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x01dd, code lost:
    
        if (r5 == null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x01df, code lost:
    
        r10 = r5.a(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x01e3, code lost:
    
        r4 = r9.k;
        r6 = r9.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x01e7, code lost:
    
        if (r4 == 0) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x01e9, code lost:
    
        r9 = r49.f;
        r13 = r9.a;
        r13[0] = 0;
        r13[1] = 0;
        r13[2] = 0;
        r14 = 4 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x01fb, code lost:
    
        r39 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0201, code lost:
    
        if (r49.E >= r49.D) goto L604;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0203, code lost:
    
        r4 = r49.F;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0205, code lost:
    
        if (r4 != 0) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x020a, code lost:
    
        if (r49.K.length > 0) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x020e, code lost:
    
        if (r49.G != false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0225, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0226, code lost:
    
        r40 = r5;
        r23 = r3;
        ((ic3) r1).c(r13, r14, r4 + r4, false);
        r9.N(0);
        r5 = r9.m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x023a, code lost:
    
        if (r5 < 0) goto L605;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x023c, code lost:
    
        r49.F = r5 - r4;
        r5 = r49.e;
        r5.N(0);
        r2.e(4, r5);
        r49.E += 4;
        r49.D += r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0255, code lost:
    
        if (r49.K.length <= 0) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x0257, code lost:
    
        if (r4 <= 0) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0259, code lost:
    
        r3 = lld.c(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x025d, code lost:
    
        if (r3 == null) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0263, code lost:
    
        switch(r3.hashCode()) {
            case -1662541442: goto L124;
            case 1331836730: goto L121;
            case 1331856911: goto L118;
            default: goto L126;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x026d, code lost:
    
        if (r3.equals("video/vvc") == false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x026f, code lost:
    
        r3 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x0283, code lost:
    
        switch(r3) {
            case 0: goto L136;
            case 1: goto L133;
            case 2: goto L130;
            default: goto L139;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0291, code lost:
    
        if (((r13[r34] & 248) >> 3) != 23) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x02ad, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x02b0, code lost:
    
        r49.H = r3;
        r2.e(r4, r9);
        r49.E += r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x02ba, code lost:
    
        if (r4 <= 0) goto L607;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x02be, code lost:
    
        if (r49.G != false) goto L608;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x02c4, code lost:
    
        if (lld.d(r13, r4, r6) == false) goto L609;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x02c6, code lost:
    
        r49.G = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x02c9, code lost:
    
        r3 = r23;
        r12 = r39;
        r5 = r40;
        r35 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x029c, code lost:
    
        if ((r13[4] & 31) != r35) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x02ab, code lost:
    
        if (((r13[4] & 126) >> 1) != 39) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x0276, code lost:
    
        if (r3.equals("video/avc") == false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x0278, code lost:
    
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x027e, code lost:
    
        if (r3.equals(r7) != false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0282, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0280, code lost:
    
        r3 = 65535;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x02af, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x02da, code lost:
    
        throw q28.a("Invalid NAL length", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0210, code lost:
    
        r4 = lld.e(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0220, code lost:
    
        if ((r4 + r4) > (r49.D - r49.E)) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x0222, code lost:
    
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x02db, code lost:
    
        r23 = r3;
        r40 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x02e1, code lost:
    
        if (r49.H == false) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x02e3, code lost:
    
        r3 = r49.g;
        r3.K(r4);
        r51 = r7;
        ((ic3) r1).c(r3.a, 0, r49.F, false);
        r2.e(r49.F, r3);
        r4 = r49.F;
        r5 = lld.m(r3.c, r3.a);
        r3.N(0);
        r3.M(r5);
        r5 = r6.v;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x030d, code lost:
    
        if (r5 != (-1)) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x0311, code lost:
    
        if (r15.a == 0) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x0313, code lost:
    
        r15.o(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x031e, code lost:
    
        r15.a(r10, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x0329, code lost:
    
        if ((r23.a() & 4) == 0) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x032b, code lost:
    
        r15.d(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0337, code lost:
    
        r49.E += r4;
        r49.F -= r4;
        r7 = r51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x0319, code lost:
    
        if (r15.a == r5) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x031b, code lost:
    
        r15.o(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x0330, code lost:
    
        r51 = r7;
        r4 = r2.f(r1, r4, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0344, code lost:
    
        r40 = r5;
        r14 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0383, code lost:
    
        r1 = r14.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0389, code lost:
    
        if (r49.G != false) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x038b, code lost:
    
        r1 = r1 | 67108864;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x038e, code lost:
    
        r19 = r1;
        r1 = r14.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0394, code lost:
    
        if (r1 == null) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0396, code lost:
    
        r22 = r1.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x039d, code lost:
    
        r17 = r10;
        r2.a(r17, r19, r49.D, 0, r22);
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x03ae, code lost:
    
        if (r39.isEmpty() != false) goto L611;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x03b0, code lost:
    
        r1 = (ct4) r39.removeFirst();
        r49.y -= r1.c;
        r2 = r1.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x03c1, code lost:
    
        if (r1.b == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x03c3, code lost:
    
        r2 = r2 + r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x03c5, code lost:
    
        r4 = r40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x03c7, code lost:
    
        if (r40 == null) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x03c9, code lost:
    
        r2 = r4.a(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x03cd, code lost:
    
        r6 = r2;
        r2 = r49.J;
        r3 = r2.length;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x03d2, code lost:
    
        if (r12 >= r3) goto L612;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x03d4, code lost:
    
        r2[r12].a(r6, 1, r1.c, r49.y, null);
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x03e2, code lost:
    
        r40 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x03e9, code lost:
    
        if (r14.c() != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x03eb, code lost:
    
        r49.C = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x03ee, code lost:
    
        r49.s = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x03f2, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x039b, code lost:
    
        r22 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x0348, code lost:
    
        r14 = r3;
        r40 = r5;
        r39 = r12;
        r3 = r14.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x034f, code lost:
    
        if (r3 == null) goto L614;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x0357, code lost:
    
        if (l9d.e(r6.t) == false) goto L614;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x0359, code lost:
    
        r4 = l9d.h(r1, r49.D, r14.m);
        r14.m = r4;
        r4 = r4.a();
        r4.w = r3.x;
        psb.w(r4, r2);
        r14.l = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0371, code lost:
    
        r3 = r49.E;
        r4 = r49.D;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x0375, code lost:
    
        if (r3 >= r4) goto L613;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x0377, code lost:
    
        r49.E += r2.f(r1, r4 - r3, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x01d7, code lost:
    
        r10 = r4.i[r3.f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:603:0x0924, code lost:
    
        throw q28.d("Atom size less than header length (unsupported).");
     */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x008e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x090d  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x092d  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0b4b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0976  */
    /* JADX WARN: Removed duplicated region for block: B:605:0x0925  */
    @Override // k94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(l94 l94Var, h21 h21Var) {
        long j;
        long j2;
        long j3;
        long j4;
        String v;
        String v2;
        long j5;
        long j6;
        long b0;
        long C;
        int i;
        char c;
        boolean z;
        char c2;
        int i2;
        long j7;
        int i3;
        long j8;
        long j9;
        long C2;
        long C3;
        l94 l94Var2 = l94Var;
        while (true) {
            byte b = this.s;
            ArrayDeque arrayDeque = this.m;
            ow4 ow4Var = this.o;
            sed sedVar = this.q;
            int i4 = this.b;
            SparseArray sparseArray = this.d;
            n28 n28Var = this.i;
            boolean z2 = true;
            if (b != 0) {
                ArrayDeque arrayDeque2 = this.n;
                zxb zxbVar = this.j;
                if (b == 1) {
                    int i5 = (int) (this.u - this.v);
                    n28 n28Var2 = this.w;
                    if (n28Var2 != null) {
                        ((ic3) l94Var).c(n28Var2.a, 8, i5, false);
                        int i6 = this.t;
                        il7 il7Var = new il7(i6, n28Var2);
                        if (!arrayDeque.isEmpty()) {
                            ((hl7) arrayDeque.peek()).f.add(il7Var);
                        } else if (i6 == 1936286840) {
                            ic3 ic3Var = (ic3) l94Var;
                            Pair l = l(ic3Var.d, n28Var2);
                            sedVar.y0((ui2) l.second);
                            LinkedHashMap linkedHashMap = (LinkedHashMap) sedVar.a;
                            this.B = ((Long) l.first).longValue();
                            if (this.M) {
                                i = 1;
                            } else {
                                i = 1;
                                this.I.f0(linkedHashMap.size() == 1 ? (u3a) l.second : sedVar.K0());
                                this.L = true;
                            }
                            if ((i4 & 256) != 0 && !this.M && linkedHashMap.size() > i) {
                                this.N = ic3Var.d;
                            }
                        } else if (i6 == 1701671783 && this.J.length != 0) {
                            n28Var2.N(8);
                            int e = lz0.e(n28Var2.m());
                            if (e == 0) {
                                v = n28Var2.v();
                                v.getClass();
                                v2 = n28Var2.v();
                                v2.getClass();
                                long C4 = n28Var2.C();
                                long C5 = n28Var2.C();
                                RoundingMode roundingMode = RoundingMode.DOWN;
                                long b02 = mhc.b0(C5, 1000000L, C4, roundingMode);
                                long j10 = this.B;
                                long j11 = j10 != -9223372036854775807L ? j10 + b02 : -9223372036854775807L;
                                j5 = b02;
                                j6 = j11;
                                b0 = mhc.b0(n28Var2.C(), 1000L, C4, roundingMode);
                                C = n28Var2.C();
                            } else if (e != 1) {
                                m00.p(e, "Skipping unsupported emsg version: ", "FragmentedMp4Extractor");
                            } else {
                                long C6 = n28Var2.C();
                                long G = n28Var2.G();
                                RoundingMode roundingMode2 = RoundingMode.DOWN;
                                j6 = mhc.b0(G, 1000000L, C6, roundingMode2);
                                long b03 = mhc.b0(n28Var2.C(), 1000L, C6, roundingMode2);
                                long C7 = n28Var2.C();
                                v = n28Var2.v();
                                v.getClass();
                                v2 = n28Var2.v();
                                v2.getClass();
                                b0 = b03;
                                C = C7;
                                j5 = -9223372036854775807L;
                            }
                            String str = v;
                            String str2 = v2;
                            byte[] bArr = new byte[n28Var2.a()];
                            n28Var2.k(0, n28Var2.a(), bArr);
                            n28 n28Var3 = new n28(this.k.p(new l64(str, str2, b0, C, bArr)));
                            int a = n28Var3.a();
                            for (c7c c7cVar : this.J) {
                                n28Var3.N(0);
                                c7cVar.e(a, n28Var3);
                            }
                            if (j6 == -9223372036854775807L) {
                                arrayDeque2.addLast(new ct4(a, j5, true));
                                this.y += a;
                            } else if (arrayDeque2.isEmpty()) {
                                if (zxbVar != null) {
                                    if (zxbVar.f()) {
                                        j6 = zxbVar.a(j6);
                                    } else {
                                        arrayDeque2.addLast(new ct4(a, j6, false));
                                        this.y += a;
                                    }
                                }
                                long j12 = j6;
                                for (c7c c7cVar2 : this.J) {
                                    c7cVar2.a(j12, 1, a, 0, null);
                                }
                            } else {
                                arrayDeque2.addLast(new ct4(a, j6, false));
                                this.y += a;
                            }
                        }
                    } else {
                        ((ic3) l94Var).l(i5, false);
                    }
                    m(((ic3) l94Var).d);
                } else if (b != 2) {
                    int i7 = 2;
                    if (b == 5) {
                        n28Var.K(16);
                        ic3 ic3Var2 = (ic3) l94Var;
                        if (ic3Var2.c(n28Var.a, 0, 16, true)) {
                            n28Var.N(0);
                            int m = n28Var.m();
                            int m2 = n28Var.m();
                            if (m == 16 && m2 == 1835430511) {
                                n28Var.O(4);
                                long C8 = n28Var.C();
                                long j13 = ic3Var2.c - C8;
                                if (C8 <= 0 || C8 > 2147483647L || j13 < 0 || j13 < this.O) {
                                    j(new ad0(this.A, this.O), h21Var);
                                } else {
                                    h21Var.a = j13;
                                    this.s = (byte) 6;
                                }
                            } else {
                                j(new ad0(this.A, this.O), h21Var);
                            }
                        } else {
                            j(new ad0(this.A, this.O), h21Var);
                        }
                        byte b2 = this.s;
                        if (b2 == 6 || b2 == 0) {
                            return 1;
                        }
                    } else if (b != 6) {
                        et4 et4Var = this.C;
                        if (et4Var != null) {
                            c = 6;
                            z = true;
                            c2 = 5;
                            break;
                        }
                        int size = sparseArray.size();
                        c = 6;
                        c2 = 5;
                        int i8 = 0;
                        et4 et4Var2 = null;
                        long j14 = Long.MAX_VALUE;
                        while (i8 < size) {
                            et4 et4Var3 = (et4) sparseArray.valueAt(i8);
                            boolean z3 = z2;
                            boolean z4 = et4Var3.n;
                            x6c x6cVar = et4Var3.b;
                            int i9 = size;
                            if (z4) {
                                i2 = i8;
                                if (et4Var3.h == x6cVar.d) {
                                    i8 = i2 + 1;
                                    size = i9;
                                    z2 = z3;
                                }
                                if (z4) {
                                }
                                if (j7 >= j14) {
                                }
                                i8 = i2 + 1;
                                size = i9;
                                z2 = z3;
                            } else {
                                i2 = i8;
                                if (et4Var3.f == et4Var3.d.b) {
                                    i8 = i2 + 1;
                                    size = i9;
                                    z2 = z3;
                                }
                                j7 = z4 ? et4Var3.d.c[et4Var3.f] : x6cVar.f[et4Var3.h];
                                if (j7 >= j14) {
                                    et4Var2 = et4Var3;
                                    j14 = j7;
                                }
                                i8 = i2 + 1;
                                size = i9;
                                z2 = z3;
                            }
                        }
                        z = z2;
                        if (et4Var2 == null) {
                            int i10 = (int) (this.x - ((ic3) l94Var2).d);
                            if (i10 < 0) {
                                throw q28.a("Offset to end of mdat was negative.", null);
                            }
                            ((ic3) l94Var2).l(i10, false);
                            h();
                        } else {
                            int i11 = (int) ((!et4Var2.n ? et4Var2.d.c[et4Var2.f] : et4Var2.b.f[et4Var2.h]) - ((ic3) l94Var2).d);
                            if (i11 < 0) {
                                bld.f("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                i11 = 0;
                            }
                            ((ic3) l94Var2).l(i11, false);
                            this.C = et4Var2;
                            et4Var = et4Var2;
                        }
                    } else {
                        ic3 ic3Var3 = (ic3) l94Var2;
                        long j15 = ((ic3) l94Var2).c - ic3Var3.d;
                        n28Var.K(8);
                        if (ic3Var3.d(n28Var.a, 0, 8, true)) {
                            n28Var.N(0);
                            int m3 = n28Var.m();
                            if (n28Var.m() != 1835430497) {
                                j(new ad0(this.A, this.O), h21Var);
                            } else {
                                int i12 = (int) j15;
                                n28 n28Var4 = new n28(i12);
                                ic3Var3.c(n28Var4.a, 0, i12, false);
                                n28Var4.N(m3 == 1 ? 16 : 8);
                                SparseArray sparseArray2 = new SparseArray();
                                SparseArray sparseArray3 = new SparseArray();
                                while (n28Var4.a() >= 8) {
                                    int i13 = n28Var4.b;
                                    long C9 = n28Var4.C();
                                    int m4 = n28Var4.m();
                                    if (C9 == 1) {
                                        if (n28Var4.a() < 8) {
                                            break;
                                        }
                                        C9 = n28Var4.u();
                                    } else if (C9 == 0) {
                                        C9 = n28Var4.c - i13;
                                    }
                                    if (C9 < (C9 == 1 ? 16 : 8)) {
                                        break;
                                    }
                                    long j16 = i13;
                                    if (C9 > n28Var4.c - j16) {
                                        break;
                                    }
                                    if (m4 != 1952871009) {
                                        j8 = C9;
                                        j9 = j16;
                                    } else if (C9 < r10 + 16) {
                                        n28Var4.N((int) (j16 + C9));
                                    } else {
                                        int e2 = lz0.e(n28Var4.m());
                                        int m5 = n28Var4.m();
                                        et4 et4Var4 = (et4) sparseArray.get(m5);
                                        if (et4Var4 == null) {
                                            n28Var4.N((int) (j16 + C9));
                                        } else {
                                            long j17 = et4Var4.d.a.c;
                                            int m6 = n28Var4.m();
                                            int i14 = (m6 >> 4) & 3;
                                            int i15 = (m6 >> 2) & 3;
                                            int i16 = m6 & 3;
                                            j8 = C9;
                                            long C10 = n28Var4.C();
                                            int i17 = i14 + 1;
                                            int i18 = i15 + 1;
                                            j9 = j16;
                                            int i19 = i16 + 1;
                                            if (((e2 == 1 ? 16L : 8L) + i17 + i18 + i19) * C10 > n28Var4.a()) {
                                                n28Var4.N((int) (j9 + j8));
                                            } else {
                                                int i20 = (int) C10;
                                                long[] jArr = new long[i20];
                                                long[] jArr2 = new long[i20];
                                                for (int i21 = 0; i21 < i20; i21++) {
                                                    if (e2 == 1) {
                                                        C2 = n28Var4.G();
                                                        C3 = n28Var4.G();
                                                    } else {
                                                        C2 = n28Var4.C();
                                                        C3 = n28Var4.C();
                                                    }
                                                    long j18 = C3;
                                                    long j19 = C2;
                                                    n28Var4.O(i17 + i18 + i19);
                                                    if (j17 != -9223372036854775807L) {
                                                        j19 = mhc.b0(j19, 1000000L, j17, RoundingMode.DOWN);
                                                    }
                                                    jArr[i21] = j19;
                                                    jArr2[i21] = j18;
                                                }
                                                sparseArray2.put(m5, jArr);
                                                sparseArray3.put(m5, jArr2);
                                            }
                                        }
                                    }
                                    n28Var4.N((int) (j9 + j8));
                                }
                                if (sparseArray2.size() == 0) {
                                    j(new ad0(this.A, this.O), h21Var);
                                } else {
                                    int i22 = -1;
                                    int i23 = -1;
                                    int i24 = 0;
                                    while (i24 < sparseArray2.size()) {
                                        int keyAt = sparseArray2.keyAt(i24);
                                        et4 et4Var5 = (et4) sparseArray.get(keyAt);
                                        if (et4Var5 != null) {
                                            int i25 = et4Var5.d.a.b;
                                            if (i22 == -1 && i25 == i7) {
                                                i22 = keyAt;
                                            } else if (i23 == -1 && i25 == 1) {
                                                i23 = keyAt;
                                            }
                                        }
                                        i24++;
                                        i7 = 2;
                                    }
                                    if (i22 == -1) {
                                        if (i23 != -1) {
                                            i3 = i23;
                                            j(new dt4(sparseArray2, sparseArray3, this.A, this.O, i3), h21Var);
                                        } else {
                                            i22 = sparseArray2.keyAt(0);
                                        }
                                    }
                                    i3 = i22;
                                    j(new dt4(sparseArray2, sparseArray3, this.A, this.O, i3), h21Var);
                                }
                            }
                        } else {
                            j(new ad0(this.A, this.O), h21Var);
                        }
                        if (this.s == 0) {
                            return 1;
                        }
                    }
                } else {
                    int size2 = sparseArray.size();
                    et4 et4Var6 = null;
                    long j20 = Long.MAX_VALUE;
                    for (int i26 = 0; i26 < size2; i26++) {
                        x6c x6cVar2 = ((et4) sparseArray.valueAt(i26)).b;
                        if (x6cVar2.o) {
                            long j21 = x6cVar2.c;
                            if (j21 < j20) {
                                et4Var6 = (et4) sparseArray.valueAt(i26);
                                j20 = j21;
                            }
                        }
                    }
                    if (et4Var6 == null) {
                        this.s = (byte) 3;
                    } else {
                        int i27 = (int) (j20 - ((ic3) l94Var).d);
                        if (i27 < 0) {
                            throw q28.a("Offset to encryption data was negative.", null);
                        }
                        ic3 ic3Var4 = (ic3) l94Var;
                        ic3Var4.l(i27, false);
                        x6c x6cVar3 = et4Var6.b;
                        n28 n28Var5 = x6cVar3.n;
                        ic3Var4.c(n28Var5.a, 0, n28Var5.c, false);
                        n28Var5.N(0);
                        x6cVar3.o = false;
                    }
                }
            } else {
                int i28 = this.v;
                n28 n28Var6 = this.l;
                if (i28 == 0) {
                    if (!((ic3) l94Var).c(n28Var6.a, 0, 8, true)) {
                        long j22 = this.N;
                        if (j22 == -1) {
                            ow4Var.d(0);
                            return -1;
                        }
                        h21Var.a = j22;
                        this.N = -1L;
                        this.I.f0(sedVar.K0());
                        this.M = true;
                        return 1;
                    }
                    this.v = 8;
                    n28Var6.N(0);
                    this.u = n28Var6.C();
                    this.t = n28Var6.m();
                }
                long j23 = this.u;
                if (j23 == 1) {
                    ((ic3) l94Var).c(n28Var6.a, 8, 8, false);
                    this.v += 8;
                    this.u = n28Var6.G();
                } else if (j23 == 0) {
                    long j24 = ((ic3) l94Var).c;
                    if (j24 == -1 && !arrayDeque.isEmpty()) {
                        j24 = ((hl7) arrayDeque.peek()).e;
                    }
                    if (j24 != -1) {
                        j = -1;
                        this.u = (j24 - ((ic3) l94Var).d) + this.v;
                        j2 = this.u;
                        int i29 = this.v;
                        j3 = i29;
                        if (j2 < j3) {
                            j4 = j3;
                        } else {
                            if (this.t != 1718773093 || i29 != 8) {
                                break;
                            }
                            this.u = j3;
                            j2 = j3;
                            j4 = j2;
                        }
                        if (this.N == j) {
                            if (this.t == 1936286840) {
                                n28Var.K((int) j2);
                                System.arraycopy(n28Var6.a, 0, n28Var.a, 0, 8);
                                ((ic3) l94Var).c(n28Var.a, 8, (int) (this.u - this.v), false);
                                sedVar.y0((ui2) l(((ic3) l94Var).e(), n28Var).second);
                            } else {
                                ((ic3) l94Var).l((int) (j2 - j4), true);
                            }
                            h();
                        } else {
                            long j25 = ((ic3) l94Var).d - i29;
                            int i30 = this.t;
                            if ((i30 == 1836019558 || i30 == 1835295092) && !this.L) {
                                long j26 = ((ic3) l94Var).c;
                                if (j26 == j || this.O != j || (i4 & 512) == 0) {
                                    this.I.f0(new ad0(this.A, j25));
                                    this.L = true;
                                } else {
                                    this.O = j25;
                                    h21Var.a = j26 - 16;
                                    this.s = (byte) 5;
                                }
                            }
                            if (this.t == 1836019558) {
                                int size3 = sparseArray.size();
                                for (int i31 = 0; i31 < size3; i31++) {
                                    x6c x6cVar4 = ((et4) sparseArray.valueAt(i31)).b;
                                    x6cVar4.getClass();
                                    x6cVar4.c = j25;
                                    x6cVar4.b = j25;
                                }
                            }
                            int i32 = this.t;
                            if (i32 == 1835295092) {
                                this.C = null;
                                this.x = j25 + this.u;
                                this.s = (byte) 2;
                            } else if (i32 == 1836019574 || i32 == 1953653099 || i32 == 1835297121 || i32 == 1835626086 || i32 == 1937007212 || i32 == 1836019558 || i32 == 1953653094 || i32 == 1836475768 || i32 == 1701082227 || i32 == 1835365473) {
                                ic3 ic3Var5 = (ic3) l94Var;
                                long j27 = ic3Var5.d;
                                long j28 = this.u;
                                long j29 = (j27 + j28) - 8;
                                if (j28 != this.v && i32 == 1835365473) {
                                    n28Var.K(8);
                                    ic3Var5.d(n28Var.a, 0, 8, false);
                                    lz0.a(n28Var);
                                    ic3Var5.l(n28Var.b, false);
                                    ic3Var5.f = 0;
                                }
                                arrayDeque.push(new hl7(this.t, j29));
                                if (this.u == this.v) {
                                    m(j29);
                                } else {
                                    h();
                                }
                            } else if (i32 == 1751411826 || i32 == 1835296868 || i32 == 1836476516 || i32 == 1936286840 || i32 == 1937011556 || i32 == 1937011827 || i32 == 1668576371 || i32 == 1937011555 || i32 == 1937011578 || i32 == 1937013298 || i32 == 1937007471 || i32 == 1668232756 || i32 == 1937011571 || i32 == 1952867444 || i32 == 1952868452 || i32 == 1953196132 || i32 == 1953654136 || i32 == 1953658222 || i32 == 1886614376 || i32 == 1935763834 || i32 == 1935763823 || i32 == 1936027235 || i32 == 1970628964 || i32 == 1935828848 || i32 == 1936158820 || i32 == 1701606260 || i32 == 1835362404 || i32 == 1701671783 || i32 == 1969517665 || i32 == 1801812339 || i32 == 1768715124) {
                                if (this.v != 8) {
                                    throw q28.d("Leaf atom defines extended atom size (unsupported).");
                                }
                                if (this.u > 2147483647L) {
                                    throw q28.d("Leaf atom with length > 2147483647 (unsupported).");
                                }
                                n28 n28Var7 = new n28((int) this.u);
                                System.arraycopy(n28Var6.a, 0, n28Var7.a, 0, 8);
                                this.w = n28Var7;
                                this.s = (byte) 1;
                            } else {
                                if (this.u > 2147483647L) {
                                    throw q28.d("Skipping atom with length > 2147483647 (unsupported).");
                                }
                                this.w = null;
                                this.s = (byte) 1;
                            }
                        }
                        if (this.s == 5) {
                            return 1;
                        }
                    }
                }
                j = -1;
                j2 = this.u;
                int i292 = this.v;
                j3 = i292;
                if (j2 < j3) {
                }
                if (this.N == j) {
                }
                if (this.s == 5) {
                }
            }
            l94Var2 = l94Var;
        }
    }

    @Override // k94
    public final boolean c(l94 l94Var) {
        de9 de9Var;
        usa a = mnd.a(l94Var, true);
        if (a != null) {
            de9Var = or5.u(a);
        } else {
            mr5 mr5Var = or5.b;
            de9Var = de9.e;
        }
        this.r = de9Var;
        return a == null;
    }

    @Override // k94
    public final void d(long j, long j2) {
        SparseArray sparseArray = this.d;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((et4) sparseArray.valueAt(i)).e();
        }
        this.n.clear();
        this.y = 0;
        ((PriorityQueue) this.o.e).clear();
        this.z = j2;
        this.m.clear();
        this.O = -1L;
        h();
    }

    @Override // k94
    public final List e() {
        return this.r;
    }

    @Override // k94
    public final void f(m94 m94Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            m94Var = new wj4(m94Var, this.a);
        }
        this.I = m94Var;
        h();
        c7c[] c7cVarArr = new c7c[2];
        this.J = c7cVarArr;
        int i3 = 0;
        vk8 vk8Var = this.p;
        if (vk8Var != null) {
            c7cVarArr[0] = vk8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            c7cVarArr[i] = this.I.c0(100, 5);
            i4 = 101;
            i++;
        }
        c7c[] c7cVarArr2 = (c7c[]) mhc.V(i, this.J);
        this.J = c7cVarArr2;
        for (c7c c7cVar : c7cVarArr2) {
            c7cVar.g(Q);
        }
        List list = this.c;
        this.K = new c7c[list.size()];
        while (i3 < this.K.length) {
            c7c c0 = this.I.c0(i4, 3);
            c0.g((jq4) list.get(i3));
            this.K[i3] = c0;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(u3a u3aVar, h21 h21Var) {
        this.I.f0(u3aVar);
        this.L = true;
        h21Var.a = this.O;
        h();
    }

    /* JADX WARN: Code restructure failed: missing block: B:440:0x0804, code lost:
    
        h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x0807, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(long j) {
        gj7 gj7Var;
        int i;
        gj7 gj7Var2;
        ArrayList arrayList;
        int i2;
        vd3 vd3Var;
        int i3;
        ArrayList arrayList2;
        vd3 vd3Var2;
        ArrayList arrayList3;
        int i4;
        ArrayList arrayList4;
        ArrayList arrayList5;
        int i5;
        int i6;
        int i7;
        int i8;
        ArrayList arrayList6;
        byte[] bArr;
        int i9;
        boolean z;
        int i10;
        int i11;
        ArrayList arrayList7;
        ArrayList arrayList8;
        int i12;
        int i13;
        int i14;
        boolean z2;
        boolean z3;
        int i15;
        vd3 vd3Var3;
        int i16;
        int i17;
        int i18;
        int i19;
        while (true) {
            ArrayDeque arrayDeque = this.m;
            if (arrayDeque.isEmpty() || ((hl7) arrayDeque.peek()).e != j) {
                break;
            }
            hl7 hl7Var = (hl7) arrayDeque.pop();
            int i20 = hl7Var.b;
            ArrayList arrayList9 = hl7Var.g;
            ArrayList arrayList10 = hl7Var.f;
            int i21 = 12;
            SparseArray sparseArray = this.d;
            int i22 = this.b;
            if (i20 == 1836019574) {
                os3 i23 = i(arrayList10);
                hl7 u = hl7Var.u(1836475768);
                u.getClass();
                SparseArray sparseArray2 = new SparseArray();
                ArrayList arrayList11 = u.f;
                int size = arrayList11.size();
                long j2 = -9223372036854775807L;
                int i24 = 0;
                while (i24 < size) {
                    il7 il7Var = (il7) arrayList11.get(i24);
                    int i25 = il7Var.b;
                    n28 n28Var = il7Var.e;
                    if (i25 == 1953654136) {
                        n28Var.N(i21);
                        arrayList3 = arrayList11;
                        Pair create = Pair.create(Integer.valueOf(n28Var.m()), new vd3(n28Var.m() - 1, n28Var.m(), n28Var.m(), n28Var.m()));
                        sparseArray2.put(((Integer) create.first).intValue(), (vd3) create.second);
                    } else {
                        arrayList3 = arrayList11;
                        if (i25 == 1835362404) {
                            n28Var.N(8);
                            j2 = lz0.e(n28Var.m()) == 0 ? n28Var.C() : n28Var.G();
                        }
                    }
                    i24++;
                    arrayList11 = arrayList3;
                    i21 = 12;
                }
                hl7 u2 = hl7Var.u(1835365473);
                gj7 f = u2 != null ? lz0.f(u2) : null;
                rw4 rw4Var = new rw4();
                il7 v = hl7Var.v(1969517665);
                if (v != null) {
                    gj7 k = lz0.k(v, (i22 & 1024) != 0);
                    rw4Var.b(k);
                    gj7Var = k;
                } else {
                    gj7Var = null;
                }
                il7 v2 = hl7Var.v(1836476516);
                v2.getClass();
                gj7 gj7Var3 = new gj7(lz0.g(v2.e));
                ArrayList j3 = lz0.j(hl7Var, rw4Var, j2, i23, (i22 & 16) != 0, false, new bt4(this, (byte) 0), false);
                int size2 = j3.size();
                if (sparseArray.size() == 0) {
                    String a = wze.a(j3);
                    int i26 = 0;
                    while (i26 < size2) {
                        d7c d7cVar = (d7c) j3.get(i26);
                        u6c u6cVar = d7cVar.a;
                        boolean z4 = u6cVar.m;
                        int i27 = u6cVar.a;
                        jq4 jq4Var = u6cVar.g;
                        int i28 = size2;
                        String str = a;
                        long j4 = u6cVar.e;
                        int i29 = u6cVar.b;
                        if (z4) {
                            c7c c0 = this.I.c0(i26, i29);
                            c0.d(j4);
                            i = i26;
                            iq4 a2 = jq4Var.a();
                            gj7Var2 = gj7Var3;
                            a2.r = pj7.n(str);
                            if (i29 == 1) {
                                int i30 = rw4Var.a;
                                i2 = i28;
                                arrayList = j3;
                                if (i30 != -1 && (i3 = rw4Var.b) != -1) {
                                    a2.Q = i30;
                                    a2.R = i3;
                                }
                            } else {
                                arrayList = j3;
                                i2 = i28;
                            }
                            vze.f(i29, f, a2, jq4Var.m, gj7Var, gj7Var2);
                            if (sparseArray2.size() == 1) {
                                vd3Var = (vd3) sparseArray2.valueAt(0);
                            } else {
                                vd3Var = (vd3) sparseArray2.get(i27);
                                vd3Var.getClass();
                            }
                            sparseArray.put(i27, new et4(c0, d7cVar, vd3Var, new jq4(a2)));
                            this.A = Math.max(this.A, j4);
                        } else {
                            arrayList = j3;
                            i = i26;
                            gj7Var2 = gj7Var3;
                            i2 = i28;
                        }
                        i26 = i + 1;
                        a = str;
                        gj7Var3 = gj7Var2;
                        size2 = i2;
                        j3 = arrayList;
                    }
                    this.I.B();
                } else {
                    ArrayList arrayList12 = j3;
                    int i31 = 0;
                    int i32 = 0;
                    while (true) {
                        arrayList2 = arrayList12;
                        if (i31 >= size2) {
                            break;
                        }
                        if (((d7c) arrayList2.get(i31)).a.m) {
                            i32++;
                        }
                        i31++;
                        arrayList12 = arrayList2;
                    }
                    y1f.p(sparseArray.size() == i32);
                    for (int i33 = 0; i33 < size2; i33++) {
                        d7c d7cVar2 = (d7c) arrayList2.get(i33);
                        u6c u6cVar2 = d7cVar2.a;
                        boolean z5 = u6cVar2.m;
                        int i34 = u6cVar2.a;
                        if (z5) {
                            et4 et4Var = (et4) sparseArray.get(i34);
                            if (sparseArray2.size() == 1) {
                                vd3Var2 = (vd3) sparseArray2.valueAt(0);
                            } else {
                                vd3Var2 = (vd3) sparseArray2.get(i34);
                                vd3Var2.getClass();
                            }
                            et4Var.d = d7cVar2;
                            et4Var.e = vd3Var2;
                            if (et4Var.l == null) {
                                et4Var.a.g(et4Var.m);
                            }
                            et4Var.e();
                        }
                    }
                }
            } else if (i20 == 1836019558) {
                int size3 = arrayList9.size();
                int i35 = 0;
                while (i35 < size3) {
                    hl7 hl7Var2 = (hl7) arrayList9.get(i35);
                    if (hl7Var2.b == 1953653094) {
                        il7 v3 = hl7Var2.v(1952868452);
                        ArrayList arrayList13 = hl7Var2.f;
                        v3.getClass();
                        n28 n28Var2 = v3.e;
                        n28Var2.N(8);
                        int m = n28Var2.m();
                        byte[] bArr2 = lz0.a;
                        et4 et4Var2 = (et4) sparseArray.get(n28Var2.m());
                        if (et4Var2 == null) {
                            i4 = size3;
                            et4Var2 = null;
                        } else {
                            x6c x6cVar = et4Var2.b;
                            if ((m & 1) != 0) {
                                long G = n28Var2.G();
                                x6cVar.b = G;
                                x6cVar.c = G;
                            }
                            vd3 vd3Var4 = et4Var2.e;
                            int m2 = (m & 2) != 0 ? n28Var2.m() - 1 : vd3Var4.a;
                            int m3 = (m & 8) != 0 ? n28Var2.m() : vd3Var4.b;
                            if ((m & 16) != 0) {
                                i4 = size3;
                                i7 = n28Var2.m();
                            } else {
                                i4 = size3;
                                i7 = vd3Var4.c;
                            }
                            x6cVar.a = new vd3(m2, m3, i7, (m & 32) != 0 ? n28Var2.m() : vd3Var4.d);
                        }
                        if (et4Var2 != null) {
                            x6c x6cVar2 = et4Var2.b;
                            long j5 = x6cVar2.p;
                            boolean z6 = x6cVar2.q;
                            et4Var2.e();
                            et4Var2.n = true;
                            il7 v4 = hl7Var2.v(1952867444);
                            if (v4 == null || (i22 & 2) != 0) {
                                x6cVar2.p = j5;
                                x6cVar2.q = z6;
                            } else {
                                n28 n28Var3 = v4.e;
                                n28Var3.N(8);
                                x6cVar2.p = lz0.e(n28Var3.m()) == 1 ? n28Var3.G() : n28Var3.C();
                                x6cVar2.q = true;
                            }
                            int size4 = arrayList13.size();
                            int i36 = 0;
                            int i37 = 0;
                            int i38 = 0;
                            while (true) {
                                i8 = 1953658222;
                                if (i36 >= size4) {
                                    break;
                                }
                                il7 il7Var2 = (il7) arrayList13.get(i36);
                                ArrayList arrayList14 = arrayList9;
                                if (il7Var2.b == 1953658222) {
                                    n28 n28Var4 = il7Var2.e;
                                    n28Var4.N(12);
                                    int E = n28Var4.E();
                                    if (E > 0) {
                                        i38 += E;
                                        i37++;
                                    }
                                }
                                i36++;
                                arrayList9 = arrayList14;
                            }
                            arrayList4 = arrayList9;
                            et4Var2.h = 0;
                            et4Var2.g = 0;
                            et4Var2.f = 0;
                            x6cVar2.d = i37;
                            x6cVar2.e = i38;
                            if (x6cVar2.g.length < i37) {
                                x6cVar2.f = new long[i37];
                                x6cVar2.g = new int[i37];
                            }
                            if (x6cVar2.h.length < i38) {
                                int i39 = (i38 * or7.I1) / 100;
                                x6cVar2.h = new int[i39];
                                x6cVar2.i = new long[i39];
                                x6cVar2.j = new boolean[i39];
                                x6cVar2.l = new boolean[i39];
                            }
                            int i40 = 0;
                            int i41 = 0;
                            int i42 = 0;
                            while (true) {
                                long j6 = 0;
                                if (i40 < size4) {
                                    il7 il7Var3 = (il7) arrayList13.get(i40);
                                    if (il7Var3.b == i8) {
                                        int i43 = i41 + 1;
                                        n28 n28Var5 = il7Var3.e;
                                        n28Var5.N(8);
                                        int m4 = n28Var5.m();
                                        byte[] bArr3 = lz0.a;
                                        i10 = size4;
                                        u6c u6cVar3 = et4Var2.d.a;
                                        i11 = i40;
                                        vd3 vd3Var5 = x6cVar2.a;
                                        String str2 = mhc.a;
                                        arrayList7 = arrayList10;
                                        x6cVar2.g[i41] = n28Var5.E();
                                        long[] jArr = x6cVar2.f;
                                        i12 = i35;
                                        i13 = i22;
                                        long j7 = x6cVar2.b;
                                        jArr[i41] = j7;
                                        if ((m4 & 1) != 0) {
                                            jArr[i41] = j7 + n28Var5.m();
                                        }
                                        boolean z7 = (m4 & 4) != 0;
                                        int i44 = vd3Var5.d;
                                        if (z7) {
                                            i44 = n28Var5.m();
                                        }
                                        boolean z8 = (m4 & 256) != 0;
                                        boolean z9 = z7;
                                        boolean z10 = (m4 & 512) != 0;
                                        boolean z11 = (m4 & 1024) != 0;
                                        boolean z12 = (m4 & 2048) != 0;
                                        boolean z13 = z11;
                                        qr5 qr5Var = u6cVar3.i;
                                        int i45 = i41;
                                        qr5 qr5Var2 = u6cVar3.j;
                                        if (qr5Var != null) {
                                            i14 = i44;
                                            z2 = z8;
                                            if (qr5Var.b != 1 || qr5Var2 == null) {
                                                arrayList8 = arrayList13;
                                            } else {
                                                if (qr5Var.a(0) == 0) {
                                                    arrayList8 = arrayList13;
                                                } else {
                                                    long a3 = qr5Var.a(0);
                                                    long j8 = u6cVar3.d;
                                                    RoundingMode roundingMode = RoundingMode.DOWN;
                                                    long b0 = mhc.b0(a3, 1000000L, j8, roundingMode);
                                                    arrayList8 = arrayList13;
                                                    i19 = b0 + mhc.b0(qr5Var2.a(0), 1000000L, u6cVar3.c, roundingMode) >= u6cVar3.e ? 0 : 0;
                                                }
                                                j6 = qr5Var2.a(i19);
                                            }
                                        } else {
                                            arrayList8 = arrayList13;
                                            i14 = i44;
                                            z2 = z8;
                                        }
                                        int[] iArr = x6cVar2.h;
                                        long[] jArr2 = x6cVar2.i;
                                        boolean[] zArr = x6cVar2.j;
                                        boolean z14 = u6cVar3.b == 2 && (i13 & 1) != 0;
                                        int i46 = x6cVar2.g[i45] + i42;
                                        long j9 = u6cVar3.c;
                                        long j10 = x6cVar2.p;
                                        while (i42 < i46) {
                                            int m5 = z2 ? n28Var5.m() : vd3Var5.b;
                                            boolean[] zArr2 = zArr;
                                            if (m5 < 0) {
                                                throw q28.a("Unexpected negative value: " + m5, null);
                                            }
                                            if (z10) {
                                                z3 = z14;
                                                i15 = n28Var5.m();
                                            } else {
                                                z3 = z14;
                                                i15 = vd3Var5.c;
                                            }
                                            if (i15 < 0) {
                                                throw q28.a("Unexpected negative value: " + i15, null);
                                            }
                                            int m6 = z13 ? n28Var5.m() : (i42 == 0 && z9) ? i14 : vd3Var5.d;
                                            if (z12) {
                                                vd3Var3 = vd3Var5;
                                                i16 = n28Var5.m();
                                                i18 = i42;
                                                i17 = i46;
                                            } else {
                                                vd3Var3 = vd3Var5;
                                                i16 = 0;
                                                i17 = i46;
                                                i18 = i42;
                                            }
                                            long b02 = mhc.b0((i16 + j10) - j6, 1000000L, j9, RoundingMode.DOWN);
                                            jArr2[i18] = b02;
                                            if (!x6cVar2.q) {
                                                jArr2[i18] = b02 + et4Var2.d.i;
                                            }
                                            iArr[i18] = i15;
                                            zArr2[i18] = ((m6 >> 16) & 1) == 0 && (!z3 || i18 == 0);
                                            j10 += m5;
                                            i42 = i18 + 1;
                                            i46 = i17;
                                            zArr = zArr2;
                                            z14 = z3;
                                            vd3Var5 = vd3Var3;
                                        }
                                        x6cVar2.p = j10;
                                        i41 = i43;
                                        i42 = i46;
                                    } else {
                                        i10 = size4;
                                        i11 = i40;
                                        arrayList7 = arrayList10;
                                        arrayList8 = arrayList13;
                                        i12 = i35;
                                        i13 = i22;
                                    }
                                    i40 = i11 + 1;
                                    size4 = i10;
                                    arrayList10 = arrayList7;
                                    i22 = i13;
                                    i35 = i12;
                                    arrayList13 = arrayList8;
                                    i8 = 1953658222;
                                } else {
                                    arrayList5 = arrayList10;
                                    ArrayList arrayList15 = arrayList13;
                                    i5 = i35;
                                    i6 = i22;
                                    u6c u6cVar4 = et4Var2.d.a;
                                    vd3 vd3Var6 = x6cVar2.a;
                                    vd3Var6.getClass();
                                    int i47 = vd3Var6.a;
                                    w6c[] w6cVarArr = u6cVar4.n;
                                    w6c w6cVar = w6cVarArr == null ? null : w6cVarArr[i47];
                                    il7 v5 = hl7Var2.v(1935763834);
                                    if (v5 != null) {
                                        w6cVar.getClass();
                                        n28 n28Var6 = v5.e;
                                        short s = w6cVar.d;
                                        n28Var6.N(8);
                                        int m7 = n28Var6.m();
                                        byte[] bArr4 = lz0.a;
                                        if ((m7 & 1) == 1) {
                                            n28Var6.O(8);
                                        }
                                        int A = n28Var6.A();
                                        int E2 = n28Var6.E();
                                        if (E2 > x6cVar2.e) {
                                            StringBuilder l = nm9.l(E2, "Saiz sample count ", " is greater than fragment sample count");
                                            l.append(x6cVar2.e);
                                            throw q28.a(l.toString(), null);
                                        }
                                        if (A == 0) {
                                            boolean[] zArr3 = x6cVar2.l;
                                            i9 = 0;
                                            for (int i48 = 0; i48 < E2; i48++) {
                                                int A2 = n28Var6.A();
                                                i9 += A2;
                                                zArr3[i48] = A2 > s;
                                            }
                                            z = false;
                                        } else {
                                            i9 = A * E2;
                                            z = false;
                                            Arrays.fill(x6cVar2.l, 0, E2, A > s);
                                        }
                                        Arrays.fill(x6cVar2.l, E2, x6cVar2.e, z);
                                        if (i9 > 0) {
                                            x6cVar2.n.K(i9);
                                            x6cVar2.k = true;
                                            x6cVar2.o = true;
                                        }
                                    }
                                    il7 v6 = hl7Var2.v(1935763823);
                                    if (v6 != null) {
                                        n28 n28Var7 = v6.e;
                                        n28Var7.N(8);
                                        int m8 = n28Var7.m();
                                        byte[] bArr5 = lz0.a;
                                        if ((m8 & 1) == 1) {
                                            n28Var7.O(8);
                                        }
                                        int E3 = n28Var7.E();
                                        if (E3 != 1) {
                                            throw q28.a("Unexpected saio entry count: " + E3, null);
                                        }
                                        x6cVar2.c += lz0.e(m8) == 0 ? n28Var7.C() : n28Var7.G();
                                    }
                                    il7 v7 = hl7Var2.v(1936027235);
                                    if (v7 != null) {
                                        k(v7.e, 0, x6cVar2);
                                    }
                                    String str3 = w6cVar != null ? w6cVar.b : null;
                                    n28 n28Var8 = null;
                                    n28 n28Var9 = null;
                                    int i49 = 0;
                                    while (true) {
                                        arrayList6 = arrayList15;
                                        if (i49 >= arrayList15.size()) {
                                            break;
                                        }
                                        il7 il7Var4 = (il7) arrayList6.get(i49);
                                        n28 n28Var10 = il7Var4.e;
                                        int i50 = il7Var4.b;
                                        if (i50 == 1935828848) {
                                            n28Var10.N(12);
                                            if (n28Var10.m() == 1936025959) {
                                                n28Var8 = n28Var10;
                                            }
                                        } else if (i50 == 1936158820) {
                                            n28Var10.N(12);
                                            if (n28Var10.m() == 1936025959) {
                                                n28Var9 = n28Var10;
                                            }
                                        }
                                        i49++;
                                        arrayList15 = arrayList6;
                                    }
                                    if (n28Var8 != null && n28Var9 != null) {
                                        n28Var8.N(8);
                                        int e = lz0.e(n28Var8.m());
                                        n28Var8.O(4);
                                        if (e == 1) {
                                            n28Var8.O(4);
                                        }
                                        if (n28Var8.m() != 1) {
                                            throw q28.d("Entry count in sbgp != 1 (unsupported).");
                                        }
                                        n28Var9.N(8);
                                        int e2 = lz0.e(n28Var9.m());
                                        n28Var9.O(4);
                                        long C = e2 >= 1 ? n28Var9.C() : 0L;
                                        if (e2 >= 2) {
                                            n28Var9.O(4);
                                        }
                                        if (n28Var9.C() != 1) {
                                            throw q28.d("Entry count in sgpd != 1 (unsupported).");
                                        }
                                        if (e2 >= 1 && C == 0) {
                                            n28Var9.O(4);
                                        }
                                        n28Var9.O(1);
                                        int A3 = n28Var9.A();
                                        int i51 = (A3 & or7.O3) >> 4;
                                        int i52 = A3 & 15;
                                        boolean z15 = n28Var9.A() == 1;
                                        if (z15) {
                                            int A4 = n28Var9.A();
                                            byte[] bArr6 = new byte[16];
                                            n28Var9.k(0, 16, bArr6);
                                            if (A4 == 0) {
                                                int A5 = n28Var9.A();
                                                byte[] bArr7 = new byte[A5];
                                                n28Var9.k(0, A5, bArr7);
                                                bArr = bArr7;
                                            } else {
                                                bArr = null;
                                            }
                                            x6cVar2.k = true;
                                            x6cVar2.m = new w6c(z15, str3, A4, bArr6, i51, i52, bArr);
                                        }
                                    }
                                    int size5 = arrayList6.size();
                                    for (int i53 = 0; i53 < size5; i53++) {
                                        il7 il7Var5 = (il7) arrayList6.get(i53);
                                        if (il7Var5.b == 1970628964) {
                                            n28 n28Var11 = il7Var5.e;
                                            n28Var11.N(8);
                                            byte[] bArr8 = this.h;
                                            n28Var11.k(0, 16, bArr8);
                                            if (Arrays.equals(bArr8, P)) {
                                                k(n28Var11, 16, x6cVar2);
                                            }
                                        }
                                    }
                                }
                            }
                            i35 = i5 + 1;
                            size3 = i4;
                            arrayList9 = arrayList4;
                            arrayList10 = arrayList5;
                            i22 = i6;
                        }
                    } else {
                        i4 = size3;
                    }
                    arrayList4 = arrayList9;
                    arrayList5 = arrayList10;
                    i5 = i35;
                    i6 = i22;
                    i35 = i5 + 1;
                    size3 = i4;
                    arrayList9 = arrayList4;
                    arrayList10 = arrayList5;
                    i22 = i6;
                }
                os3 i54 = i(arrayList10);
                if (i54 != null) {
                    int size6 = sparseArray.size();
                    for (int i55 = 0; i55 < size6; i55++) {
                        et4 et4Var3 = (et4) sparseArray.valueAt(i55);
                        u6c u6cVar5 = et4Var3.d.a;
                        vd3 vd3Var7 = et4Var3.b.a;
                        String str4 = mhc.a;
                        int i56 = vd3Var7.a;
                        w6c[] w6cVarArr2 = u6cVar5.n;
                        w6c w6cVar2 = w6cVarArr2 == null ? null : w6cVarArr2[i56];
                        os3 a4 = i54.a(w6cVar2 != null ? w6cVar2.b : null);
                        iq4 a5 = et4Var3.m.a();
                        a5.w = a4;
                        jq4 jq4Var2 = new jq4(a5);
                        if (et4Var3.l != null) {
                            et4Var3.l = jq4Var2;
                        } else {
                            et4Var3.a.g(jq4Var2);
                        }
                    }
                }
                if (this.z != -9223372036854775807L) {
                    int size7 = sparseArray.size();
                    for (int i57 = 0; i57 < size7; i57++) {
                        et4 et4Var4 = (et4) sparseArray.valueAt(i57);
                        long j11 = this.z;
                        int i58 = et4Var4.f;
                        while (true) {
                            x6c x6cVar3 = et4Var4.b;
                            if (i58 < x6cVar3.e && x6cVar3.i[i58] <= j11) {
                                if (x6cVar3.j[i58]) {
                                    et4Var4.i = i58;
                                }
                                i58++;
                            }
                        }
                    }
                    this.z = -9223372036854775807L;
                }
            } else if (!arrayDeque.isEmpty()) {
                ((hl7) arrayDeque.peek()).g.add(hl7Var);
            }
        }
    }

    @Override // k94
    public final k94 a() {
        return this;
    }

    @Override // k94
    public final void release() {
    }
}
