// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ahi extends tri {
    private static final ahi zzb;
    private bsi zzA;
    private bsi zzB;
    private bsi zzC;
    private zmi zzD;
    private int zzE;
    private int zzF;
    private iji zzG;
    private int zzH;
    private xgi zzI;
    private bsi zzJ;
    private iji zzK;
    private int zzL;
    private int zzM;
    private int zzN;
    private int zzO;
    private int zzP;
    private int zzQ;
    private tni zzR;
    private ngi zzS;
    private nhi zzT;
    private jfi zzU;
    private cli zzV;
    private wmi zzW;
    private ili zzX;
    private bsi zzY;
    private int zzZ;
    private tli zzaa;
    private bsi zzab;
    private boolean zzac;
    private boolean zzad;
    private int zzae;
    private sfi zzaf;
    private qmi zzag;
    private tki zzah;
    private sii zzai;
    private qli zzaj;
    private hni zzak;
    private uii zzal;
    private int zzam;
    private int zzan;
    private int zzao;
    private bsi zzap;
    private ioi zzaq;
    private int zzd;
    private int zze;
    private long zzf;
    private long zzg;
    private int zzh;
    private cki zzi;
    private dmi zzj;
    private zji zzk;
    private sji zzl;
    private tgi zzm;
    private ami zzn;
    private fgi zzo;
    private qni zzp;
    private pji zzr;
    private znh zzs;
    private int zzv;
    private nli zzw;
    private bsi zzz;
    private byte zzar = 2;
    private String zzq = "";
    private String zzt = "";
    private String zzu = "";
    private String zzx = "";
    private wri zzy = uri.d;

    static {
        ahi ahiVar = new ahi();
        zzb = ahiVar;
        tri.e(ahi.class, ahiVar);
    }

    public ahi() {
        pti ptiVar = pti.d;
        this.zzz = ptiVar;
        this.zzA = ptiVar;
        this.zzB = ptiVar;
        this.zzC = ptiVar;
        this.zzJ = ptiVar;
        this.zzY = ptiVar;
        this.zzab = ptiVar;
        this.zzap = ptiVar;
    }

    public static ygi m() {
        return (ygi) zzb.j();
    }

    public static ygi n(ahi ahiVar) {
        sri j = zzb.j();
        tri triVar = j.a;
        if (!triVar.equals(ahiVar)) {
            if (!j.b.g()) {
                tri triVar2 = (tri) triVar.h(4, null);
                oti.c.a(triVar2.getClass()).d(triVar2, j.b);
                j.b = triVar2;
            }
            tri triVar3 = j.b;
            oti.c.a(triVar3.getClass()).d(triVar3, ahiVar);
        }
        return (ygi) j;
    }

    public static /* synthetic */ void o(ahi ahiVar, int i) {
        ahiVar.zzd |= TLObject.FLAG_31;
        ahiVar.zzQ = i;
    }

    public static /* synthetic */ void p(ahi ahiVar, ngi ngiVar) {
        ahiVar.zzS = ngiVar;
        ahiVar.zze |= 2;
    }

    public static /* synthetic */ void q(ahi ahiVar, nhi nhiVar) {
        ahiVar.zzT = nhiVar;
        ahiVar.zze |= 4;
    }

    public static void r(ahi ahiVar, kgi kgiVar) {
        bsi bsiVar = ahiVar.zzY;
        if (!((jqi) bsiVar).a) {
            bsiVar = tri.b(bsiVar);
            ahiVar.zzY = bsiVar;
        }
        bsiVar.add(kgiVar);
    }

    public static /* synthetic */ void s(ahi ahiVar, sfi sfiVar) {
        ahiVar.zzaf = sfiVar;
        ahiVar.zze |= TLObject.FLAG_12;
    }

    public static /* synthetic */ void t(ahi ahiVar, long j) {
        ahiVar.zzd |= 2;
        ahiVar.zzg = j;
    }

    public static /* synthetic */ void u(ahi ahiVar, String str) {
        ahiVar.zzd |= 2048;
        ahiVar.zzq = str;
    }

    public static /* synthetic */ void v(ahi ahiVar, String str) {
        str.getClass();
        ahiVar.zzd |= TLObject.FLAG_14;
        ahiVar.zzt = str;
    }

    public static /* synthetic */ void w(ahi ahiVar, String str) {
        str.getClass();
        ahiVar.zzd |= 32768;
        ahiVar.zzu = str;
    }

    public static /* synthetic */ void x(ahi ahiVar, int i) {
        ahiVar.zzd |= 65536;
        ahiVar.zzv = i;
    }

    public static /* synthetic */ void y(ahi ahiVar, String str) {
        ahiVar.zzd |= 262144;
        ahiVar.zzx = str;
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzar);
        }
        if (i2 == 2) {
            return new qti(zzb, "\u0001@\u0000\u0002\u0001@@\u0000\t\u0001\u0001ဂ\u0000\u0002ဂ\u0001\u0003᠌\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဈ\u000e\nဉ\b\u000bဉ\t\fဉ\n\rဈ\u000b\u000eဉ\f\u000fဉ\r\u0010ဉ\u0011\u0011ဈ\u0012\u0012\u0016\u0013\u001b\u0014\u001b\u0015\u001b\u0016\u001b\u0017᠌\u0014\u0018ဉ\u0018\u0019\u001b\u001aဉ\u0019\u001b᠌\u001b\u001cင\u001c\u001dင\u001d\u001eင\u001e\u001fဆ\u001f ဉ !ဉ!\"ဉ##᠌\u0015$ဉ\u0016%ᐉ$&ဉ%'ဉ&(\u001b)᠌'*ဉ(+\u001b,᠌\u001a-ဇ).ဇ*/᠌+0ဉ,1င\u00172ဉ-3ဉ.4ဉ05ဉ16ဉ27᠌38᠌49᠌5:\u001b;ဈ\u000f<ဉ6=ဉ/>ဉ\u0013?ဉ\"@င\u0010", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", kfi.x, "zzi", "zzj", "zzk", "zzl", "zzm", "zzt", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzw", "zzx", "zzy", "zzz", fki.class, "zzA", wki.class, "zzB", zii.class, "zzC", bni.class, "zzE", asi.x, "zzI", "zzJ", iji.class, "zzK", "zzM", fh5.s, "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzU", "zzF", qii.x, "zzG", "zzV", "zzW", "zzX", "zzY", kgi.class, "zzZ", cri.x, "zzaa", "zzab", qgi.class, "zzL", cj2.s, "zzac", "zzad", "zzae", qii.s, "zzaf", "zzH", "zzag", "zzah", "zzaj", "zzak", "zzal", "zzam", hjh.n, "zzan", cri.w, "zzao", qh7.n, "zzap", kni.class, "zzu", "zzaq", "zzai", "zzD", "zzT", "zzv"});
        }
        if (i2 == 3) {
            return new ahi();
        }
        if (i2 == 4) {
            return new ygi(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzar = triVar == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final ngi l() {
        ngi ngiVar = this.zzS;
        return ngiVar == null ? ngi.n() : ngiVar;
    }
}
