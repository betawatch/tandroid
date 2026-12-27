// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class deh extends zoh {
    private static final deh zzb;
    private hph zzA;
    private hph zzB;
    private hph zzC;
    private dkh zzD;
    private int zzE;
    private int zzF;
    private mgh zzG;
    private int zzH;
    private aeh zzI;
    private hph zzJ;
    private mgh zzK;
    private int zzL;
    private int zzM;
    private int zzN;
    private int zzO;
    private int zzP;
    private int zzQ;
    private ykh zzR;
    private qdh zzS;
    private qeh zzT;
    private mch zzU;
    private fih zzV;
    private akh zzW;
    private lih zzX;
    private hph zzY;
    private int zzZ;
    private xih zzaa;
    private hph zzab;
    private boolean zzac;
    private boolean zzad;
    private int zzae;
    private vch zzaf;
    private ujh zzag;
    private whh zzah;
    private vfh zzai;
    private uih zzaj;
    private mkh zzak;
    private xfh zzal;
    private int zzam;
    private int zzan;
    private int zzao;
    private hph zzap;
    private nlh zzaq;
    private int zzd;
    private int zze;
    private long zzf;
    private long zzg;
    private int zzh;
    private fhh zzi;
    private hjh zzj;
    private chh zzk;
    private vgh zzl;
    private wdh zzm;
    private ejh zzn;
    private jdh zzo;
    private vkh zzp;
    private sgh zzr;
    private clg zzs;
    private int zzv;
    private rih zzw;
    private hph zzz;
    private byte zzar = 2;
    private String zzq = "";
    private String zzt = "";
    private String zzu = "";
    private String zzx = "";
    private cph zzy = aph.d;

    static {
        deh dehVar = new deh();
        zzb = dehVar;
        zoh.e(deh.class, dehVar);
    }

    public deh() {
        vqh vqhVar = vqh.d;
        this.zzz = vqhVar;
        this.zzA = vqhVar;
        this.zzB = vqhVar;
        this.zzC = vqhVar;
        this.zzJ = vqhVar;
        this.zzY = vqhVar;
        this.zzab = vqhVar;
        this.zzap = vqhVar;
    }

    public static beh m() {
        return (beh) zzb.j();
    }

    public static beh n(deh dehVar) {
        yoh j = zzb.j();
        zoh zohVar = j.a;
        if (!zohVar.equals(dehVar)) {
            if (!j.b.g()) {
                zoh zohVar2 = (zoh) zohVar.h(4, null);
                uqh.c.a(zohVar2.getClass()).d(zohVar2, j.b);
                j.b = zohVar2;
            }
            zoh zohVar3 = j.b;
            uqh.c.a(zohVar3.getClass()).d(zohVar3, dehVar);
        }
        return (beh) j;
    }

    public static /* synthetic */ void o(deh dehVar, int i) {
        dehVar.zzd |= TLObject.FLAG_31;
        dehVar.zzQ = i;
    }

    public static /* synthetic */ void p(deh dehVar, qdh qdhVar) {
        dehVar.zzS = qdhVar;
        dehVar.zze |= 2;
    }

    public static /* synthetic */ void q(deh dehVar, qeh qehVar) {
        dehVar.zzT = qehVar;
        dehVar.zze |= 4;
    }

    public static void r(deh dehVar, ndh ndhVar) {
        hph hphVar = dehVar.zzY;
        if (!((onh) hphVar).a) {
            hphVar = zoh.b(hphVar);
            dehVar.zzY = hphVar;
        }
        hphVar.add(ndhVar);
    }

    public static /* synthetic */ void s(deh dehVar, vch vchVar) {
        dehVar.zzaf = vchVar;
        dehVar.zze |= TLObject.FLAG_12;
    }

    public static /* synthetic */ void t(deh dehVar, long j) {
        dehVar.zzd |= 2;
        dehVar.zzg = j;
    }

    public static /* synthetic */ void u(deh dehVar, String str) {
        dehVar.zzd |= 2048;
        dehVar.zzq = str;
    }

    public static /* synthetic */ void v(deh dehVar, String str) {
        str.getClass();
        dehVar.zzd |= TLObject.FLAG_14;
        dehVar.zzt = str;
    }

    public static /* synthetic */ void w(deh dehVar, String str) {
        str.getClass();
        dehVar.zzd |= 32768;
        dehVar.zzu = str;
    }

    public static /* synthetic */ void x(deh dehVar, int i) {
        dehVar.zzd |= 65536;
        dehVar.zzv = i;
    }

    public static /* synthetic */ void y(deh dehVar, String str) {
        dehVar.zzd |= 262144;
        dehVar.zzx = str;
    }

    @Override // zoh
    public final Object h(int i, zoh zohVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzar);
        }
        if (i2 == 2) {
            return new wqh(zzb, "\u0001@\u0000\u0002\u0001@@\u0000\t\u0001\u0001ဂ\u0000\u0002ဂ\u0001\u0003᠌\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဈ\u000e\nဉ\b\u000bဉ\t\fဉ\n\rဈ\u000b\u000eဉ\f\u000fဉ\r\u0010ဉ\u0011\u0011ဈ\u0012\u0012\u0016\u0013\u001b\u0014\u001b\u0015\u001b\u0016\u001b\u0017᠌\u0014\u0018ဉ\u0018\u0019\u001b\u001aဉ\u0019\u001b᠌\u001b\u001cင\u001c\u001dင\u001d\u001eင\u001e\u001fဆ\u001f ဉ !ဉ!\"ဉ##᠌\u0015$ဉ\u0016%ᐉ$&ဉ%'ဉ&(\u001b)᠌'*ဉ(+\u001b,᠌\u001a-ဇ).ဇ*/᠌+0ဉ,1င\u00172ဉ-3ဉ.4ဉ05ဉ16ဉ27᠌38᠌49᠌5:\u001b;ဈ\u000f<ဉ6=ဉ/>ဉ\u0013?ဉ\"@င\u0010", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", nch.y, "zzi", "zzj", "zzk", "zzl", "zzm", "zzt", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzw", "zzx", "zzy", "zzz", ihh.class, "zzA", zhh.class, "zzB", cgh.class, "zzC", gkh.class, "zzE", gph.x, "zzI", "zzJ", mgh.class, "zzK", "zzM", qr5.r, "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzU", "zzF", tfh.x, "zzG", "zzV", "zzW", "zzX", "zzY", ndh.class, "zzZ", hoh.x, "zzaa", "zzab", tdh.class, "zzL", yn2.s, "zzac", "zzad", "zzae", tfh.s, "zzaf", "zzH", "zzag", "zzah", "zzaj", "zzak", "zzal", "zzam", jgg.h, "zzan", hoh.w, "zzao", vt7.h, "zzap", pkh.class, "zzu", "zzaq", "zzai", "zzD", "zzT", "zzv"});
        }
        if (i2 == 3) {
            return new deh();
        }
        if (i2 == 4) {
            return new beh(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzar = zohVar == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final qdh l() {
        qdh qdhVar = this.zzS;
        return qdhVar == null ? qdh.n() : qdhVar;
    }
}
