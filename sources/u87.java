// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class u87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ jlb c;

    public /* synthetic */ u87(rd7 rd7Var, jlb jlbVar, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = jlbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jlb jlbVar = this.c;
        rd7 rd7Var = this.b;
        switch (b) {
            case 0:
                rd7Var.g(jlbVar);
                break;
            case 1:
                rd7Var.getNotificationCenter().k(93, jlbVar);
                break;
            case 2:
                rd7Var.E(jlbVar.id, true);
                break;
            case 3:
                rd7Var.getNotificationCenter().k(93, jlbVar);
                break;
            case 4:
                rd7Var.getNotificationCenter().k(jq7.A5, Long.valueOf(jlbVar.id), Boolean.valueOf(jlbVar.forum), Boolean.valueOf(jlbVar.forum_tabs), Boolean.valueOf(jlbVar.forum_sidebar));
                break;
            default:
                rd7Var.m5(null);
                rd7Var.getNotificationCenter().k(jq7.c6, Long.valueOf(jlbVar.id), Boolean.valueOf(jlbVar.collapsed_in_dialogs));
                rd7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }
}
