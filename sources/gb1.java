// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class gb1 implements s36, Serializable {
    public static final Object NO_RECEIVER = fb1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient s36 reflected;
    private final String signature;

    public gb1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // s36
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // s36
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public s36 compute() {
        s36 s36Var = this.reflected;
        if (s36Var != null) {
            return s36Var;
        }
        s36 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public s36 computeReflected() {
        uh9.a.getClass();
        return this;
    }

    @Override // r36
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public t36 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return uh9.a(cls);
        }
        uh9.a.getClass();
        return new f38(cls);
    }

    @Override // s36
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract s36 getReflected();

    @Override // s36
    public x36 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // s36
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // s36
    public y36 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // s36
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // s36
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // s36
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
